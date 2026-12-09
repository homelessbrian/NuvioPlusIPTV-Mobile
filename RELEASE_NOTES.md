# Nuvio + IPTV Mobile

## Highlights
- **Now on iPhone and iPad:** Corey has brought Nuvio + IPTV Mobile to iOS, and his latest build is up to date with this release. It uses the same Nuvio account sync, so your setup comes with you. Get it from [Corey's latest release](https://github.com/CoreyHayward/NuvioPlusIPTV-IOS/releases/latest)
- **Profiles & Sync:** profiles, sync and backups now live on one page in Settings. You can also choose, setting by setting, what's shared between profiles and what syncs to your other devices, and copy only some settings to another profile. Live TV keeps one **Sync & backups** row that opens it
- **One Calendar:** Nuvio Mobile's new Calendar (Agenda and Month, with landscape and tablet layouts) with everything from ours built in: games, shows in your guide, recordings and reminders
- **Backup Channels for series recordings:** when catch-up fails for a series episode, it's saved from the same channel in another playlist instead. Copies are found automatically, and **Backup Channels** in the series menu lets you untick any or turn it off
- **Game Autoplay** (Settings › Live TV › Sports): tap a game and it starts playing right away, with an option to check the streams first
- **Network folder Home and Away addresses:** add a second address (like Tailscale) for when you're away from home
- **Search Settings** now finds Live TV settings too and jumps straight to them

## Live TV
- **Recently watched:** remove one channel, or long-press the group to clear it
- **Assign EPG** shows each guide's channel IDs and marks the one in use
- A **24-hour clock** switch under Channel display
- Backups now find copies of a channel even when playlists space its name differently ("itv1" and "itv 1")
- Playlists that use newer Kodi DRM lines now play

## Recordings and downloads
- Your place in a recording, its watched tick and the minutes left are remembered and synced across your phones and TVs
- Downloads are shared by every profile on the phone, like on the TV. Hidden and PIN-locked playlists stay hidden on each profile

## Sports
- Follow all of a sport's leagues at once, follow a whole league from Pick your teams, and turn every found league on or off in Edit League List
- A live game with no channel yet is looked for right away and plays once it's found
- Finding games in your guide is much faster
- No alerts for the game you're watching, and goal pop-ups only for low-scoring sports
- Fight weight classes show in full on the game page
- Added the CONCACAF W Championship

## Settings
- Each profile keeps its own menu and tab choices, like on the TV
- Crash reports can be shared as a file, so they're easy to attach on Discord

## From Nuvio Mobile 1.1.0-beta.6
- Nuvio's new episode Calendar with alerts, now merged with ours
- Premieres of series in your library show in Continue Watching
- Drag to reorder your add-ons
- Many player, subtitle and translation fixes from the Nuvio team

## Fixed
- The app no longer closes when opening the Library in French
- Xtream servers with a folder in their address (like http://host/iptv) now work
- Sports scores load with the app's VPN on, and in countries where they failed with "HTTP 403"
- Add-on channel lists keep working when the add-on changes its address, instead of failing until removed and re-added
- Long add-on channel lists in settings can be scrolled to the end
- A half-finished guide file from your provider no longer wipes your guide
- Sports leagues no longer disappear when the league list fails to load
- Sports channel checks give timed-out streams longer on Recheck
- Network folder recordings no longer stop after a daily time limit on newer Android versions
- Favorite channels stay when their group is hidden, and channel moves made on the TV show up on the phone
- Hiding or removing a copied channel no longer removes its other copies
- Sync never wipes groups or favorites when a list is missing, and the first sync on a new phone combines both sides. A backup is made automatically before a risky sync
- VPN: the OpenVPN status recovers by itself, the full-app WireGuard VPN can no longer crash the app, and profiles can be imported with your own file manager
- HDR channels no longer look dark in Multiview
- When a channel stops sending during a pause, it plays to the end of what was saved, then goes back to live with a message

## Special thanks
- [@ghbarker](https://github.com/ghbarker) (bArKEr)
- [@CoreyHayward](https://github.com/CoreyHayward) (Corey), for the iPhone and iPad version
- Our Discord mods, for keeping the server running and helping everyone out
