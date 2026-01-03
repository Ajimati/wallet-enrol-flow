# Wallet login (Android, Kotlin)

![Kotlin](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![license](https://img.shields.io/badge/license-MIT-green)

A guided capture screen that coaches the user into a good enrolment photo before saving them. Signs a user into a mobile wallet with a live face check and asks for a second check on bigger transfers.

> Sample-quality code written against the SDK's Kotlin reference. Pin the aar build you use.

## Features

- SDK-driven oval capture with coaching
- Your own review panel
- Quality and duplicate checks
- Retake before saving

## Quick start

- [ ] Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/` (plus the capture module for the guided screen).
- [ ] Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- [ ] Sync Gradle in Android Studio (JDK 17).
- [ ] Use a physical device; liveness needs a real camera.
- [ ] Tap *Start enrolment*, follow the oval, then fill in the name and the wallet id on the review panel.

## Configuration

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.85 | similarity needed to count as the same user |
| `Policy.LIVENESS` | 0.65 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 20 | seconds before the same user can trigger again |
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

When you outgrow a single on-device check, [idv-agent](https://github.com/faceonlive/idv-agent) is the FaceOnLive reference for the complete identity-verification flow.

## License

MIT. See `LICENSE`.
