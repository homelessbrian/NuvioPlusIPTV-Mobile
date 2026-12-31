# Test build notes

<!--
Public Beta notes: what's changed on dev since the last public Beta (Release Beta to Users). Users read
these, so write them like release notes: short, what's new and what's fixed, no "To test" steps and nothing
internal. The same change goes in PRIVATE_TEST_NOTES.md too, with its "To test" steps. When the "What
changed" box is left empty, the Beta uses this list (headings with nothing under them are left out) and then
removes the lines it used. Lines that went out in a Stable release (Release Stable to Users) are removed
too. Typing in the box uses the box instead and leaves this file alone.
-->

## Final Beta before Stable
- This is the last Beta before the Stable release. If something isn't working, please tell us in #support on Discord now, so we can fix it in time.

## New

## From Nuvio Mobile 1.1.0

## Good to know

## Fixed
- Torrents now stay inside the VPN when it's set to Full app: they wait until it's connected, and stop if it drops. They could start on your normal connection before. HTTP and HTTP + HTTPS don't cover torrents, and the VPN page now says so.
- The VPN page says clearly that what the VPN protects is blocked when it fails.
- NuTube keeps 2.5× and 3× for the next video and Short, instead of going back to 2×.
- Downloads saved in a folder on a card or drive that's no longer there, or whose file was already deleted, can be removed from Downloads. If the file is still on the drive, it stays there.

## Thanks
