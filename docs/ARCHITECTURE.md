# OpenSchedule architecture

The Android app uses Kotlin and Android Views in one module, android/app. The application ID is org.example.rsreuwidget. The source directories below are relative to [the package root](../android/app/src/main/java/org/example/rsreuwidget).

- MainActivity.kt coordinates the lifecycle and screen state. The ui directory contains screen rendering, navigation, settings controls and dialogs.
- schedule contains lesson models, time calculations and schedule retrieval. The network and workers directories cover requests and background refreshes.
- widgets renders the timetable and next lesson with RemoteViews. Keep changes to lesson types and timing consistent with the app.
- campus, journal, contacts and library contain university services.
- settings and themes store preferences and resolve palettes. Lain, Atheism, Noctiflora and Kyouran share the artwork-aware controls. Noctiflora has two palettes. Kyouran retains the HIGAN storage key and uses the fine filament border with the spider lily backdrop. Both widgets reuse button and lesson artwork through small bitmap layers in RemoteViews. An independent, non-interactive ImageView draws a nine-patch over the perimeter. Keep decorative details out of its stretch zones and within the existing padding. Send resource IDs through RemoteViews and leave background opacity independent. In the shared layouts, widget_backdrop.xml holds the scene and solid fill inside the frame. Keep widget_root transparent to avoid square corners outside the ornament.
- settings/DisplayOptions.kt defines stored button opacity (75 by default, shown as 25% transparency), lesson alignment (centered for artwork themes, left for other themes) and outer frame switch. ui/settings/ExtraSettings.kt renders these preferences. ThemeControls.kt and BetaControls.kt apply alpha to button fills only. ScheduleScreen.kt and WidgetRenderer.kt align only lesson content. WidgetText.kt handles both styled text and custom fonts.
- pets contains the catalog and animation code. Numeric IDs are persistent. Keep removed IDs reserved. Artwork goes in assets/pets and feature-res, with attribution in CREDITS.md and the bundled notices.

Use JDK 21 and Android SDK 35. Run Gradle from android. The wrapper builds with ./gradlew assembleDebug or gradlew.bat assembleDebug on Windows.
