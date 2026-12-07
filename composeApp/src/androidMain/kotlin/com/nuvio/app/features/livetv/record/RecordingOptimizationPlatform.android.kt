package com.nuvio.app.features.livetv.record

import android.app.Activity
import android.app.Application
import android.content.Context
import android.os.Bundle
import com.nuvio.app.features.livetv.record.optimize.AndroidHevcOptimizer
import com.nuvio.app.features.livetv.record.optimize.HevcConversionResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.withContext
import nuvio.composeapp.generated.resources.Res
import nuvio.composeapp.generated.resources.livetv_rec_optimization_converted
import nuvio.composeapp.generated.resources.livetv_rec_optimization_not_enough_space
import nuvio.composeapp.generated.resources.livetv_rec_optimization_not_ready
import nuvio.composeapp.generated.resources.livetv_rec_optimization_saved
import org.jetbrains.compose.resources.getString
import java.io.File
import java.util.UUID
import kotlin.coroutines.coroutineContext

internal actual object RecordingOptimizationPlatform {
    private val resumed = MutableStateFlow(false)
    actual val foreground: StateFlow<Boolean> = resumed
    private var registered = false

    fun initialize(context: Context) {
        if (registered) return
        val application = context.applicationContext as? Application ?: return
        registered = true
        application.registerActivityLifecycleCallbacks(object : Application.ActivityLifecycleCallbacks {
            private var activities = 0
            override fun onActivityResumed(activity: Activity) { activities++; resumed.value = true }
            override fun onActivityPaused(activity: Activity) { activities = (activities - 1).coerceAtLeast(0); resumed.value = activities > 0 }
            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) = Unit
            override fun onActivityStarted(activity: Activity) = Unit
            override fun onActivityStopped(activity: Activity) = Unit
            override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) = Unit
            override fun onActivityDestroyed(activity: Activity) = Unit
        })
    }

    actual fun unavailableReason(): String? {
        val context = RecordingPlatform.context() ?: return LiveTvRecorder.text("Recording conversion is not ready on this device") { getString(Res.string.livetv_rec_optimization_not_ready) }
        return AndroidHevcOptimizer(context).unavailableReason()
    }

    actual suspend fun convert(recording: LiveTvRecording, progress: (Int) -> Unit): RecordingOptimizationState = withContext(Dispatchers.IO) {
        val context = RecordingPlatform.context() ?: return@withContext skipped(getString(Res.string.livetv_rec_optimization_not_ready))
        com.nuvio.app.features.livetv.record.documents.RecordingDocumentOptimization.convertIfDocument(recording, progress)?.let { return@withContext it }
        val dir = File(recording.dir).canonicalFile
        check(RecordingPlatform.ownsRecordingDirectory(recording.dir, recording.id)) { "Recording folder changed" }
        val transaction = RecordingOptimizationCommit()
        if (transaction.recover(recording)) return@withContext RecordingOptimizationState("DONE", 100, getString(Res.string.livetv_rec_optimization_converted))
        val source = File(dir, recording.fileName).canonicalFile
        check(source.parentFile == dir && source.isFile) { "Recording file changed" }
        val bytes = source.length()
        if (dir.usableSpace < bytes + (256L shl 20)) return@withContext skipped(getString(Res.string.livetv_rec_optimization_not_enough_space))
        val optimizer = AndroidHevcOptimizer(context)
        optimizer.unavailableReason()?.let { return@withContext skipped(it) }
        val before = transaction.readInfo(dir)
        val modified = source.lastModified()
        val output = File(dir, "hevc-${UUID.randomUUID()}.part.mp4")
        var prepared: RecordingOptimizationCommit.Prepared? = null
        try {
            when (val result = optimizer.convert(source, output, progress)) {
                is HevcConversionResult.Skipped -> skipped(result.reason)
                is HevcConversionResult.Ready -> {
                    coroutineContext.ensureActive()
                    if (!RecordingOptimization.canRun()) throw kotlinx.coroutines.CancellationException("Playback or recording started")
                    val ready = transaction.prepare(recording, source, output, before, bytes, modified).also { prepared = it }
                    val conversionJob = coroutineContext[Job]
                    // UI playback entry and this tiny final publication execute on the same dispatcher.
                    // Native renames are atomic; the old media is kept until metadata and state agree.
                    withContext(NonCancellable) {
                        withContext(Dispatchers.Main.immediate) {
                            if (conversionJob?.isActive != true || !RecordingOptimization.canRun()) throw kotlinx.coroutines.CancellationException("Playback or recording started")
                            check(LiveTvRecorder.optimized(recording, ready.media.name, ready.bytes) { transaction.commit(ready) }) { "Recording changed during conversion" }
                        }
                        // Cancellation waits for this commit/cleanup boundary, never halfway through it.
                        transaction.recover(recording)
                    }
                    RecordingOptimizationState("DONE", 100, getString(Res.string.livetv_rec_optimization_saved, ((bytes - ready.bytes).coerceAtLeast(0) / (1024 * 1024)).toInt()))
                }
            }
        } finally {
            output.delete()
            prepared?.let(transaction::discard)
        }
    }

    private fun skipped(reason: String) = RecordingOptimizationState("SKIPPED", message = reason)
}
