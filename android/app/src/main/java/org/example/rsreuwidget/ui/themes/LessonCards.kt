package org.example.rsreuwidget.ui

import android.graphics.drawable.GradientDrawable
import android.view.View
import org.example.rsreuwidget.MainActivity

internal fun MainActivity.style_card(view: View, active: Boolean) {
	if (palette.artwork != null) {
		view.background = art_control(lesson = true)
		view.isSelected = active
		view.setPadding(dp(14), dp(13), dp(13), dp(13))
	} else if (active) {
		view.background = GradientDrawable().apply {
			setStroke(dp(1), palette.accent)
			cornerRadius = dp(5).toFloat()
		}
		view.setPadding(dp(9), dp(7), dp(13), dp(7))
	}
}
