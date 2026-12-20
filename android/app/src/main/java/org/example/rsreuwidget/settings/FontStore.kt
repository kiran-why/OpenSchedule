package org.example.rsreuwidget.settings

import android.content.Context
import android.graphics.Typeface
import org.example.rsreuwidget.themes.ScheduleTheme
import org.example.rsreuwidget.themes.schedule_theme

internal class FontStore(private val context: Context) {
	val names = listOf("System Mono", "JetBrains Mono", "GNU Unifont", "Fira Code", "System Serif")
	private val paths = listOf(null, "fonts/jetbrains_mono.ttf", "fonts/unifont.otf", "fonts/fira_code.ttf")
	private companion object {
		val cache = mutableMapOf<Int, Typeface>()
	}



	fun saved(theme: ScheduleTheme = schedule_theme(context)): Int {
		val last = if (theme.artwork == null) paths.lastIndex else names.lastIndex
		val prefs = preferences(context)
		val default = theme.artwork?.font ?: 2
		// Old settings persisted the previous theme default even if the selector was untouched.
		if ((theme == ScheduleTheme.LAIN || theme == ScheduleTheme.ATHEISM) && !prefs.contains(theme.font_key)) {
			val old_default = if (theme == ScheduleTheme.LAIN) 3 else 4
			val previous = prefs.getInt("interface_font_${theme.name}", default)
			return if (previous == old_default) default else previous.coerceIn(0, last)
		}
		return prefs.getInt(theme.font_key, default).coerceIn(0, last)
	}



	fun load(index: Int): Typeface = synchronized(cache) { cache.getOrPut(index) {
		if (index == 4) return@getOrPut Typeface.SERIF

		val path = paths[index]
		if (path == null) Typeface.MONOSPACE else try {
			Typeface.createFromAsset(context.assets, path)
		} catch (_: RuntimeException) {
			Typeface.MONOSPACE
		}
	} }
}

private val optical_ratios = mutableMapOf<Typeface, Float>()

internal fun optical_ratio(context: Context, face: Typeface): Float = synchronized(optical_ratios) {
	optical_ratios.getOrPut(face) {
		val reference = FontStore(context).load(2)
		if (face == reference) return@getOrPut 1f
		val paint = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply { textSize = 128f }
		val bounds = android.graphics.Rect()
		fun ink_height(typeface: Typeface): Int {
			paint.typeface = typeface
			val sample = "Hxag0189АБЖабря"
			return sample.indices.sumOf { i ->
				paint.getTextBounds(sample, i, i + 1, bounds)
				bounds.height()
			}
		}
		ink_height(reference).toFloat() / ink_height(face).coerceAtLeast(1)
	}
}

internal fun typography_scale(context: Context, face: Typeface) = optical_ratio(context, face) * text_scale(context)
