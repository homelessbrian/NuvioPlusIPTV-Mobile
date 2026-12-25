# Private test build notes

<!--
Private test notes: what's changed on dev since the last private test build (Build Private Test
App). Every change gets the same line here AND in TEST_NOTES.md. When the "What changed" box is
left empty, the private test build uses this list (headings with nothing under them are left out)
and then removes the lines it used, so the next one only shows what's new since. Typing in the box
uses the box instead and leaves this file alone.
-->

## Live TV

## Recordings


## Faster and lighter


## Sports
- Fixed: Sports no longer says it couldn't reach the scores service when only one league has a problem (ESPN dropped rugby's Nations Championship). A league that fails is also asked less often. Please leave Sports open for a while and check that the red message stays away, and that it does appear after a few minutes offline.

## Other
- Fixed: a stray \ showed in front of apostrophes and quote marks in some texts, in every language.
- Playback › Up Next: "Are You Still Watching?" now always shows. It is greyed out, with a note, while Auto-play Next Episode is off.
- Sports: leagues like FIBA, EuroLeague and Liga ACB no longer go missing from the league lists, or show without a name in Following, when the page opens quickly.
