package org.example.rsreuwidget.ui

import android.R.attr
import android.content.res.ColorStateList
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.InsetDrawable
import android.graphics.drawable.LayerDrawable
import android.os.Build
import android.view.Gravity
import android.widget.EditText
import androidx.core.graphics.ColorUtils
import org.example.rsreuwidget.MainActivity
import org.example.rsreuwidget.themes.ScheduleTheme
import org.example.rsreuwidget.settings.preferences
import org.example.rsreuwidget.settings.tr

internal const val control_style_key = "beta_control_style"

private enum class ControlStyle { ORNAMENT, CARDS, LINES }

private val MainActivity.control_style: ControlStyle
	get() = when (preferences(this).getString(control_style_key, null)) {
		"CARDS" -> ControlStyle.CARDS
		"LINES" -> ControlStyle.LINES
		else -> ControlStyle.ORNAMENT
	}


internal fun MainActivity.beta_controls(on_change: () -> Unit) {
	content.addView(settings_label(tr(this, "Fields, buttons and menus", "Поля, кнопки и меню", "Champs, boutons et menus")))
	content.addView(text("Lain · Atheism · Noctiflora · Kyouran", 13f, muted))
	val styles = listOf(tr(this, "Ornament", "Орнамент", "Ornement"),
		tr(this, "Cards", "Карточки", "Cartes"), tr(this, "Lines", "Линии", "Lignes"))
	content.addView(choice_row(styles, control_style.ordinal) { index ->
		val style = ControlStyle.entries[index]
		if (style != control_style) {
			preferences(this).edit().putString(control_style_key, style.name).apply()
			on_change()
		}
	})
}


internal fun ScheduleTheme.control_highlight() = ColorUtils.blendARGB(selected, accent, .14f)


private fun control_colors(disabled: Int, pressed: Int, focused: Int, selected: Int, normal: Int) =
	ColorStateList(arrayOf(intArrayOf(-attr.state_enabled), intArrayOf(attr.state_pressed),
		intArrayOf(attr.state_focused), intArrayOf(attr.state_selected), intArrayOf(attr.state_checked),
		intArrayOf(attr.state_activated), intArrayOf()),
		intArrayOf(disabled, pressed, focused, selected, selected, selected, normal))


// Keep the original theme ornaments on windows. The alternatives use native Android layers.
internal fun MainActivity.art_control(input: Boolean = false, lesson: Boolean = false): Drawable {
	val style = control_style
	val opacity = if (input || lesson) 100 else org.example.rsreuwidget.settings.button_opacity(this)
	if (!input && style == ControlStyle.ORNAMENT)
		return ThemeControl(palette, resources, quiet = false, button_fill = opacity, lesson = lesson)

	val card = style == ControlStyle.CARDS
	val highlight = palette.control_highlight()
	val fill = GradientDrawable().apply {
		cornerRadius = dp(when (style) {
			ControlStyle.CARDS -> 12
			ControlStyle.LINES -> 0
			ControlStyle.ORNAMENT -> if (palette.noctiflora) 9 else 3
		}).toFloat()
		fun paper(color: Int) = ColorUtils.setAlphaComponent(color, 255 * opacity / 100)
		setColor(control_colors(paper(palette.surface), paper(highlight), paper(if (input) palette.selected else highlight),
			paper(palette.selected), paper(if (input || !card) palette.background else palette.surface)))
	}
	val accent = control_colors(palette.border, palette.primary, if (input) palette.accent else palette.muted, palette.accent, palette.browse_border)
	if (style == ControlStyle.ORNAMENT) {
		fill.setStroke(dp(2), accent)
		return InsetDrawable(fill, dp(2))
	}
	val marker = GradientDrawable().apply { setColor(accent) }
	val layered = LayerDrawable(arrayOf(fill, marker)).apply {
		if (card) {
			setLayerGravity(1, Gravity.START or Gravity.FILL_VERTICAL)
			setLayerWidth(1, dp(if (input) 4 else 3))
			setLayerInset(1, dp(3), dp(9), dp(3), dp(9))
		} else {
			setLayerGravity(1, Gravity.BOTTOM or Gravity.FILL_HORIZONTAL)
			setLayerHeight(1, dp(if (input) 2 else 1).coerceAtLeast(1))
		}
	}
	return InsetDrawable(layered, dp(2))
}


internal fun MainActivity.style_input(field: EditText) = with(field) {
	if (palette.artwork == null) {
		terminal_input_style(palette.primary)
		return@with
	}
	if (maxLines == 1) imeOptions = android.view.inputmethod.EditorInfo.IME_ACTION_DONE
	backgroundTintList = null
	background = art_control(input = true)
	defaultFocusHighlightEnabled = false
	setPadding(dp(12), dp(6), dp(12), dp(6))
	setTextColor(control_colors(palette.muted, palette.primary, palette.primary, palette.primary, palette.primary))
	setHintTextColor(palette.muted)
	highlightColor = (palette.accent and 0x00FFFFFF) or 0x44000000
	if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
		textCursorDrawable = GradientDrawable().apply {
			setColor(palette.accent)
			setSize(dp(2).coerceAtLeast(1), -1)
		}
	}
}
