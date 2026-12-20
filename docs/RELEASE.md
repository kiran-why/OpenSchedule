# Release checks

1. Check versionName and versionCode in android/app/build.gradle.kts. Update README.md, CREDITS.md and the [release notes](releases/1.3.0.md).
2. Review asset rights and bundled license notices. Resolve missing rights before public distribution.
3. Build from a clean source tree with JDK 21 and Android SDK 35. Run ./gradlew assembleDebug assembleRelease in android. Test an in-place update, preferences, navigation, timetable, theme variants, widgets and pets.
4. Sign the release APK with the existing release key outside the source tree. Compare the certificate SHA-256 from apksigner verify --print-certs with the previous official release. Keep credentials out of Git.
5. Review all paths in the proposed Git tree, including previously tracked build outputs. Publish only the verified signed APK with the matching version tag and release notes.
