package org.example.rsreuwidget.themes

import android.content.Context
import android.graphics.Color
import org.example.rsreuwidget.R
import org.example.rsreuwidget.settings.preferences

internal data class ThemeArtwork(val backdrop: Int, val widget: Int, val emblem: Int, val font: Int, val pet: Int)

internal data class ScheduleTheme(val name: String, val label: String, val background: Int, val surface: Int,
	val primary: Int, val muted: Int, val border: Int, val selected: Int, val on_selected: Int,
	val accent: Int, val cat_height: Int, val show_logo: Boolean,
	val system_font: Boolean, val light_system_bars: Boolean, val browse_fill: Int, val browse_border: Int,
	val lecture_color: Int? = null, val practice_color: Int? = null, val lab_color: Int? = null, val background_image: String? = null, val custom_icons: Map<String, String> = emptyMap(),
	val artwork: ThemeArtwork? = null) {
	val noctiflora: Boolean get() = name == "NOCTIFLORA"
	val background_key: String get() = if (artwork == null) "background_enabled" else "background_enabled_$name"
	val font_key: String get() = if (artwork == null) "interface_font" else "interface_font_${name}_v2"
	val pet_key: String get() = if (artwork == null && cat_height > 0) "cat_choice" else "cat_choice_$name"
	val icon_key: String get() = if (artwork != null) "icon_style_$name" else if (name == "RSREU") "rsreu_pixel_icons" else "student_menu_icons"
	val ordinal: Int get() = values().indexOfFirst { it.name == name }.coerceAtLeast(0)
	companion object {
		val SHHWARE = ScheduleTheme("SHHWARE", "Shhware", Color.BLACK, Color.BLACK, Color.WHITE, 0xFFA0A0A0.toInt(),
			0xFF333333.toInt(), 0xFF252525.toInt(), Color.WHITE, Color.WHITE, 64, true, false, false, Color.BLACK, Color.WHITE)
		val SOFTPAW = ScheduleTheme("SOFTPAW", "Softpaw", 0xFFFFFAFD.toInt(), Color.WHITE, 0xFF51345D.toInt(), 0xFF795B86.toInt(),
			0xFFE5CFEA.toInt(), 0xFFEEDAF8.toInt(), 0xFF51345D.toInt(), 0xFFAD5297.toInt(), 96, false, false, true,
			0xFFF7EAFB.toInt(), 0xFFBE96CE.toInt())
		val RSREU = ScheduleTheme("RSREU", "RSREU", Color.WHITE, 0xFFE5EDF3.toInt(), 0xFF142F44.toInt(), 0xFF2D4659.toInt(),
			0xFF8298A8.toInt(), 0xFFD5E5EF.toInt(), 0xFF142F44.toInt(), 0xFF005A91.toInt(), 0, false, true, true,
			0xFFE5EDF3.toInt(), 0xFF005A91.toInt())
		val CUSTOM = SHHWARE.copy(name = "CUSTOM", label = "Custom", show_logo = false)
		private fun scene(name: String, label: String, bg: Long, fg: Long, accent: Long, surface: Long) =
			SHHWARE.copy(name = name, label = label, background = bg.toInt(), surface = surface.toInt(), primary = fg.toInt(),
				muted = fg.toInt(), border = surface.toInt(), selected = surface.toInt(), on_selected = fg.toInt(),
				accent = accent.toInt(), show_logo = false, browse_fill = bg.toInt(), browse_border = accent.toInt())
		val JUNGLE = scene("JUNGLE", "Jungle", 0xFF10251B, 0xFFE2F4CF, 0xFFA8D982, 0xFF294B32)
		val AQUATIC = scene("AQUATIC", "Aquatic", 0xFF102C3B, 0xFFE1F7FF, 0xFF76DCD5, 0xFF20475C)
		val WINTER = scene("WINTER", "Winter", 0xFF172C42, 0xFFF1F9FF, 0xFFFFCE86, 0xFF32495C)
		val SPACE = scene("SPACE", "Space", 0xFF151328, 0xFFF0E5FF, 0xFFBC9BFF, 0xFF302849)
		val DESERT = scene("DESERT", "Desert", 0xFF302219, 0xFFFFEACB, 0xFFF6BD79, 0xFF59402B)
		val LAIN = SHHWARE.copy(
			name = "LAIN", label = "Lain", show_logo = false,
			background = 0xFF08090B.toInt(), surface = 0xFF14161A.toInt(),
			primary = 0xFFF6F6F4.toInt(), muted = 0xFFD0D2D7.toInt(), border = 0xFF666970.toInt(),
			selected = 0xFF282A2D.toInt(), on_selected = Color.WHITE, accent = 0xFFFFBEC2.toInt(),
			browse_fill = 0xFF14161A.toInt(), browse_border = 0xFFA8ABB2.toInt(),
			lecture_color = 0xFFBDE6D7.toInt(), practice_color = 0xFFBDDEFF.toInt(), lab_color = 0xFFFFC1CB.toInt(),
			artwork = ThemeArtwork(R.drawable.backdrop_lain, R.drawable.scene_lain, R.drawable.emblem_lain,
				font = 2, pet = 24))
		val ATHEISM = SHHWARE.copy(
			name = "ATHEISM", label = "Atheism", show_logo = false,
			background = 0xFF130F13.toInt(), surface = 0xFF241A1B.toInt(),
			primary = 0xFFFFF3DC.toInt(), muted = 0xFFE0CEB7.toInt(), border = 0xFF896C49.toInt(),
			selected = 0xFF532B24.toInt(), on_selected = 0xFFFFF4D6.toInt(), accent = 0xFFFFD37F.toInt(),
			browse_fill = 0xFF241A1B.toInt(), browse_border = 0xFFCCA770.toInt(),
			lecture_color = 0xFFC5E5C1.toInt(), practice_color = 0xFFBBDFFA.toInt(), lab_color = 0xFFFFBBA9.toInt(),
			artwork = ThemeArtwork(R.drawable.backdrop_atheism, R.drawable.scene_atheism, R.drawable.emblem_atheism,
				font = 2, pet = 25))
		val NOCTIFLORA = SHHWARE.copy(
			name = "NOCTIFLORA", label = "Noctiflora", show_logo = false,
			background = 0xFF10070F.toInt(), surface = 0xFF22101C.toInt(), primary = 0xFFFFEFF2.toInt(),
			muted = 0xFFEFC1D4.toInt(), border = 0xFF95546F.toInt(), selected = 0xFF632140.toInt(),
			on_selected = Color.WHITE, accent = 0xFFFF93BB.toInt(),
			browse_fill = 0xFF22101C.toInt(), browse_border = 0xFFD7799D.toInt(),
			lecture_color = 0xFFBDE8CB.toInt(), practice_color = 0xFFBDDFFF.toInt(), lab_color = 0xFFFFB0D1.toInt(),
			artwork = ThemeArtwork(R.drawable.lily_dark, R.drawable.lily_dark_wide, R.drawable.emblem_lily, 2, 26))
		val NOCTIFLORA_LIGHT = NOCTIFLORA.copy(
			background = 0xFFFFF7F0.toInt(), surface = 0xFFFFFCF6.toInt(), primary = 0xFF391327.toInt(),
			muted = 0xFF683448.toInt(), border = 0xFFB76B85.toInt(), selected = 0xFFF7CCDA.toInt(),
			on_selected = 0xFF45122A.toInt(), accent = 0xFF871844.toInt(), light_system_bars = true,
			browse_fill = 0xFFFFF8F4.toInt(), browse_border = 0xFF9D3F65.toInt(),
			lecture_color = 0xFF0B4C2D.toInt(), practice_color = 0xFF104077.toInt(), lab_color = 0xFF731944.toInt(),
			artwork = ThemeArtwork(R.drawable.lily_light, R.drawable.lily_light_wide, R.drawable.emblem_lily_ink, 2, 26))
		val HIGAN = SHHWARE.copy(
			name = "HIGAN", label = "Kyouran", show_logo = false,
			background = 0xFF09090A.toInt(), surface = 0xFF151517.toInt(),
			primary = 0xFFF3F3F3.toInt(), muted = 0xFFCBCCCE.toInt(), border = 0xFF89898B.toInt(),
			selected = 0xFF38383D.toInt(), on_selected = 0xFFFFFFFF.toInt(), accent = 0xFFE8E9EA.toInt(),
			browse_fill = 0xFF151517.toInt(), browse_border = 0xFFC5C2BE.toInt(),
			lecture_color = 0xFFBAE4CB.toInt(), practice_color = 0xFFAFD6FF.toInt(), lab_color = 0xFFFFB8AD.toInt(),
			artwork = ThemeArtwork(R.drawable.higan_bloom, R.drawable.higan_bloom_wide, R.drawable.emblem_higan,
				font = 2, pet = 33))

		fun values() = arrayOf(SHHWARE, SOFTPAW, RSREU, JUNGLE, AQUATIC, WINTER, SPACE, DESERT, CUSTOM, LAIN, ATHEISM, NOCTIFLORA, HIGAN)
	}
}



internal fun ScheduleTheme.with_appearance(context: Context): ScheduleTheme =
	if (noctiflora && preferences(context).getBoolean("noctiflora_light", false)) ScheduleTheme.NOCTIFLORA_LIGHT else this



internal fun schedule_theme(context: Context): ScheduleTheme {
	if (preferences(context).getBoolean("daily_theme", false)) {
		val themes = theme_choices(context).map { it.second }
		return themes[Math.floorMod(java.time.LocalDate.now().toEpochDay(), themes.size.toLong()).toInt()]
	}
	val name = preferences(context).getString("interface_theme", ScheduleTheme.SHHWARE.name)
	if (name == "VIKUSYA") return ScheduleTheme.SOFTPAW
	if (name == "CUSTOM" || name?.startsWith("CUSTOM:") == true) return custom_theme(context, name)
	return ScheduleTheme.values().firstOrNull { it.name == name }?.with_appearance(context) ?: ScheduleTheme.SHHWARE
}



internal fun migrate_theme(context: Context) {
	val prefs = preferences(context)
	if (prefs.getString("interface_theme", null) == "VIKUSYA")
		prefs.edit().putString("interface_theme", ScheduleTheme.SOFTPAW.name).apply()
}



internal fun ScheduleTheme.lesson_color(type: String): Int = when (org.example.rsreuwidget.schedule.lesson_kind(type)) {
	"CREDIT" -> when {
		noctiflora && light_system_bars -> 0xFF644000.toInt()
		light_system_bars -> 0xFF805600.toInt()
		else -> 0xFFFFDF54.toInt()
	}
	"LECTURE" -> lecture_color ?: if (light_system_bars) 0xFF28733D.toInt() else 0xFF81C784.toInt()
	"PRACTICE" -> practice_color ?: if (light_system_bars) 0xFF185FA7.toInt() else 0xFF64B5F6.toInt()
	"LAB" -> lab_color ?: if (light_system_bars) 0xFF7846A1.toInt() else 0xFFCE93D8.toInt()
	else -> muted
}
