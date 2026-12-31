# Nuvio + IPTV Mobile 1.1.1

Easier setup, new game cards, settings that match your TV, and a lot of fixes.

## Highlights
- **First-time setup:** right after signing in, one page asks what you want to connect: IPTV, add-ons, debrid, media servers, NuTube, Music, tracking and Usenet. If your account is already set up, you go straight to the app
- **Matches your TV:** the same settings, the same names, and what you watch and how Live TV works stays in step between your phone and TVs. How things look stays separate
- **Four game card styles,** the same as on the TV: Split, Gradient, Stacked and Tiles. Your games look the same everywhere, from Search to the Calendar
- **On Demand opens with a banner** of titles you have, like Home, and you can put its Trending, genre and director rows on Home
- **Settings in one place:** everything we add to Nuvio is now under **Settings › Live TV & extras**
- **Updated to Nuvio Mobile 1.1.0**

## Good to know before you update
- Many settings moved to **Settings › Live TV & extras**. Your choices stay as they were
- **Trakt users:** Trakt is moving to a new sign-in address on February 1, and this version uses it. Update before then to stay connected
- The first time you open Sports, it asks which card style you want. Change it anytime under **Match Card Design**
- Parental controls now also cover recordings, downloads and channel links, and unlocked groups lock again after 5 minutes away from the app
- Update all your phones and TVs, so everything syncs the same way

## Live TV
- **Move several channels or groups at once:** long-press to select them in Manage, then drag
- **Hide a group** by holding it
- **New choices:** starting group, start in full screen, buffer size, sorting, channel numbering, country flags and two-line titles
- **Assign EPG** has a tab for each guide
- Your favorites and recent channels show right away while a big playlist loads
- **Sleep timer** in the player
- **Paused TV:** changing channel asks first, so you don't lose your place
- **Backups** finds more copies of a channel, and lists ones from other countries under their country
- **Stream format** for each Xtream playlist, and a **Box type** for Stalker portals that only accept one model
- **VPN:** scores, artwork and trailers can load outside a Full app VPN if they're blocked inside it. It's off by default, and those sites then see your home address. Channels, playlists and add-ons always stay in the VPN
- Live TV pauses when headphones are unplugged
- Big add-on playlists that took half an hour to add now take minutes, and big playlists use less memory

## Sports
- **My Sports:** the big card has your live games and today's, and the row under it is what's coming up
- **Point Spread** (off by default): the favorite and the betting line on games, and whether the favorite is covering
- **Alerts for Leagues I Follow** (off by default): scoring alerts for every game in a league, not only your teams. Basketball and other high-scoring sports only send the final score
- **Winter sports:** biathlon, alpine and cross-country skiing, ski jumping and more
- **World Juniors hockey,** with team crests and group tables
- **Pick Your Teams** has every league, including Boxing, UFC, Formula 1, MotoGP, Darts and WWE
- **All / IPTV / Add-ons** buttons on a game's channel list
- Races and golf show the leaders on the card, and fight cards say who is fighting
- College games are found on channels that use a school's short name
- Games are found in guides in more languages, such as Hebrew, Arabic, Russian, Greek, Chinese and Japanese
- Hide Scores covers more places

## NuTube and Music
- **Playback speed** from 0.25× to 3×, and a volume boost for quiet videos
- **Live streams:** go back in the stream, then jump forward with **Go live**
- **Up next** in full screen: swipe up on the video
- **Not interested** works on every video, and Shorts start almost at once
- Video cards show views and when the video was uploaded
- **Podcasts** have their own section in your downloads and pick up where you stopped
- **Shuffle all** for downloaded music

## Movies, shows and downloads
- **Tidy View rows on Home:** Trending, Popular or Top Rated from your own playlists, or your genres and directors. In **Settings › Home Layout**, choose **Add a row**, then On Demand
- **Skip Intro** can recognize openings by their sound (off by default, in Settings › Playback › Skip segments)
- **Seek thumbnails** work on more videos, and can use Seekr's pictures with your own free key (off by default)
- **Posters** follow your poster service, or else the add-on highest in your list. Recordings use them too
- Continue Watching plays your provider's titles straight from your provider
- Take On Demand out of the menu and still find its titles in Search and your stream lists
- Downloaded NuTube videos play in the main player and pick up where you stopped
- Keep NuTube videos inside the app, or move them all to another folder

## Sync
- NuTube and Music settings, Usenet providers and indexers, Xtream backup servers and update times now sync with your TVs
- **Applies to** on a setting picks which profiles and devices it's for
- If a different account signs in, the app asks before syncing

## From Nuvio Mobile 1.1.0
- Faster, more reliable automatic subtitle sync
- Subtitles and audio tracks you pick are kept more reliably, including styled (ASS) subtitles from add-ons
- New icons for Watched and Add to library on title pages
- Your place is kept when a source changes or fails, and a stream that dies partway no longer marks it as watched
- The next episode is looked for first in the add-on you're watching from
- New Usenet filters and search modes for each indexer
- More openings and endings can be skipped
- Add-ons you add, remove or move are no longer undone by an older synced list

## Fixed

**Live TV, guide and recordings**
- Favorites, hidden channels and your own groups no longer disappear on every device when playlists are left out of sync
- Favorites, groups and the guides you pick are combined between devices, and changes made during a sync are kept
- Protected (Widevine) channels play in the normal player, not only in Multiview
- Recording, pause and rewind work on channels whose .ts links are really HLS
- More Stalker portals play
- The app no longer runs out of memory while the guide updates
- A failed or half-finished update no longer replaces your channels, guide or On Demand titles, and add-on channels no longer disappear when the add-on is busy
- Guides that list channels late or leave out end times no longer lose shows, and times are right in half-hour time zones, such as India's
- Guide search finds titles with accents
- Back-to-back recordings no longer lose the second show
- Recordings only say they're set once they're really saved, and saving a catch-up show stops before your phone runs out of storage
- A playlist turned off for a profile is no longer used for its series recordings or reminders
- Reminders ring for every profile that set them
- Problem reports no longer include your playlist logins

**Sports**
- Live games stay on Today after midnight until they end
- Opening the app no longer brings up alerts for games that ended while it was closed
- With Score Delay on, you see the current score right away when the app opens
- Edit League List lets you turn any league on or off again, including your teams' leagues
- Sports no longer shows a scores error when only one league has a problem
- Games with the USA or Czechia find their add-on streams
- Game streams from add-ons stay listed when you reopen a game, and get a fresh link when they stop

**NuTube and Music**
- NuTube and Music no longer stop after 30 to 60 seconds, and NuTube live streams play again
- The screen stays on while a NuTube video or Short plays
- NuTube lists no longer stop early, and channels you hid stay hidden
- NuTube downloads no longer fail for some videos, including kids' videos, and the quality limit works on upright videos
- Long music playlists play to the end, radio no longer repeats the same song, and songs without a video no longer crash the app
- Last.fm plays made offline are sent later, and long Google Drive uploads no longer stop after an hour
- The longer Music fades work

**Movies, shows and the rest**
- Episodes with embedded streams show your add-ons' streams again
- An expired link opens the same file again, never a different one
- On Demand: View All no longer opens empty, the right season's episode plays, and new episodes show up within a day
- Continue Watching no longer shows tomorrow's episode as out today
- Torrents stay inside the VPN when it's set to Full app: they wait for it, and stop if it drops
- Downloads whose file or drive is gone can be removed
- You're no longer signed out of Trakt when it only has a passing problem
- Remember audio track can be turned off
- Many missing translations

## Special thanks
- Scottrulz, who found why protected channels only played in Multiview and sent a fix
- [@dwk001](https://github.com/dwk001), for Point Spread and better college game matching
- [@david325345](https://github.com/david325345), for recognizing openings by sound
- [@CoreyHayward](https://github.com/CoreyHayward) (Corey), for showing the current score right away with Score Delay on
- deirdeezy, who found why USA games missed their add-on streams and sent a fix
