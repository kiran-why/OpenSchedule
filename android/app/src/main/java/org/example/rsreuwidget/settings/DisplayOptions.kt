package org.example.rsreuwidget.settings

import android.content.Context
import org.example.rsreuwidget.pets.available_extra_pets
import org.example.rsreuwidget.themes.ScheduleTheme
import org.example.rsreuwidget.themes.schedule_theme

internal fun text_scale(context: Context): Float = preferences(context).getInt("text_scale", 100).coerceIn(85, 125) / 100f
internal fun cats_enabled(context: Context): Boolean {
	if (!preferences(context).getBoolean("cats_enabled", true)) return false
	val theme = schedule_theme(context)
	return theme.cat_height > 0 || cat_choice(context, theme) != 0
}
internal fun sounds_enabled(context: Context) = preferences(context).getBoolean("sounds_enabled", true)
internal fun cat_chaos_enabled(context: Context): Boolean {
	return org.example.rsreuwidget.themes.schedule_theme(context).name == "SOFTPAW" && preferences(context).getBoolean("heart_catch_chaos", false)
}
internal fun background_enabled(context: Context, theme: ScheduleTheme = schedule_theme(context)): Boolean {
	val default = theme.artwork != null || theme.background_image != null || theme.name in listOf("JUNGLE","AQUATIC","WINTER","SPACE","DESERT")
	return preferences(context).getBoolean(theme.background_key, default)
}
internal fun cat_choice(context: Context, theme: ScheduleTheme): Int {
	val saved = preferences(context).getInt(theme.pet_key, 0)
	val choice = if (saved == 15) 14 else saved
	return if (choice in 0..7 || choice == 16 || available_extra_pets(context).any { it.id == choice }) choice else 0
}
internal fun finished_policy(context: Context) = preferences(context).getInt("finished_policy", 0).coerceIn(0, 2)
internal fun launch_screen(context: Context) = preferences(context).getInt("launch_screen", 0).coerceIn(0, 3)



internal fun resolved_cat_choice(choice: Int, theme: ScheduleTheme): Int {
	if (choice != 0) return choice
	return theme.artwork?.pet ?: when (theme) {
		ScheduleTheme.SOFTPAW -> 7
		ScheduleTheme.DESERT -> 16
		else -> 2
	}
}



internal const val default_button_opacity = 75
internal fun button_opacity(context: Context) =
	preferences(context).getInt("button_opacity", default_button_opacity).coerceIn(0, 100)
internal fun lesson_centered(context: Context, theme: ScheduleTheme) =
	preferences(context).getBoolean("lesson_centered", theme.artwork != null)
internal fun widget_outer_frame(context: Context) = preferences(context).getBoolean("widget_outer_frame", true)
internal fun widget_cards_enabled(context: Context) = preferences(context).getBoolean("widget_cards_enabled", true)
internal fun widget_class_stripe_enabled(context: Context) = preferences(context).getBoolean("widget_class_stripe_enabled", false)
internal fun widget_pets_enabled(context: Context) = preferences(context).getBoolean("widget_pets_enabled", false)
internal fun widget_animation_enabled(context: Context) = preferences(context).getBoolean("widget_animation_enabled", false)
