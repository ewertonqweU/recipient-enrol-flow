# recipient-enrol-flow

![Android 7+](https://img.shields.io/badge/Android-7.0%2B-3DDC84) ![on-device](https://img.shields.io/badge/inference-on--device-orange)

A guided capture screen that coaches the recipient into a good enrolment photo before saving them. Opens the right locker for the person it was sent to, without a code.

> Usable as a starting point; not hardened for production.

## Features

- SDK-driven oval capture with coaching
- Your own review panel
- Quality and duplicate checks
- Retake before saving

## Quick start

- **SDK:** `app/libs/` needs the FaceOnLive aar (plus the capture module for the guided screen); it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- **Licence:** Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- **Build:** Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- **Device:** Use a physical device; liveness needs a real camera.
- **Try it:** Tap *Start enrolment*, follow the oval, then fill in the name and the locker no. on the review panel.

## Configuration

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.80 | similarity needed to count as the same recipient |
| `Policy.LIVENESS` | 0.55 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 10 | seconds before the same recipient can trigger again |
| `Policy.MAX_FAILS` | 3 | failed tries before it hands over to a person |

Tune these on photos from your own devices before trusting them.

## Project layout

- `App.kt`
- `EnrolActivity.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Ui.kt`
- `res/layout/panel_enrol.xml`

## Roadmap

- [x] SDK-driven oval capture with coaching
- [ ] Capture two angles per person
- [ ] Show the quality report on the review panel
- [ ] Re-enrol flow for people who keep failing
- [ ] Large-text mode for assisted enrolment

## Related

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.

## License

MIT. See `LICENSE`.
