package org.example.rsreuwidget.ui

import android.content.res.ColorStateList
import android.widget.LinearLayout
import android.widget.ProgressBar
import org.example.rsreuwidget.MainActivity
import org.example.rsreuwidget.schedule.LessonProgress
import org.example.rsreuwidget.settings.tr

internal fun MainActivity.add_lesson_progress(card: LinearLayout, info: LessonProgress) {
	val bar = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply {
		max = 100
		progress = info.percent
		progressTintList = ColorStateList.valueOf(palette.accent)
	}
	card.addView(bar, LinearLayout.LayoutParams(-1, dp(5)))
	val minutes = info.remaining
	val percent = info.percent
	val label = tr(this, "$minutes min left · $percent%", "Осталось $minutes мин · $percent%", "Reste $minutes min · $percent%")
	card.addView(text(label, 12f, muted))
}
