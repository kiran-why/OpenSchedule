package org.example.rsreuwidget.ui

import android.widget.LinearLayout
import org.example.rsreuwidget.R
import org.example.rsreuwidget.MainActivity
import org.example.rsreuwidget.settings.tr

internal fun MainActivity.render_journal() {
	campus.journal_tab = campus.journal_tab.coerceIn(0, 1)
	val labels = listOf(tr(this, "Attestation", "Аттестация", "Évaluation"), tr(this, "Marks", "Ведомость", "Résultats"))
	val tabs = choice_row(labels, campus.journal_tab) {
		campus.journal_tab = it
		render_schedule()
	}
	val toolbar = row()
	toolbar.addView(tabs, LinearLayout.LayoutParams(0, -2, 1f))
	toolbar.addView(journal_actions(), LinearLayout.LayoutParams(-2, -2))
	content.addView(toolbar)
	section_gap(8)
	render_attestation()
}



