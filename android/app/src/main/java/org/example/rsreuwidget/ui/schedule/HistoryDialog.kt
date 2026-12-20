package org.example.rsreuwidget.ui

import org.example.rsreuwidget.MainActivity
import org.example.rsreuwidget.schedule.ChangeEntry
import org.example.rsreuwidget.schedule.history_key
import org.example.rsreuwidget.schedule.read_history
import org.example.rsreuwidget.schedule.summary
import org.example.rsreuwidget.settings.preferences
import org.example.rsreuwidget.settings.settings
import org.example.rsreuwidget.settings.tr

internal fun MainActivity.history_label() = tr(this, "Change history", "История изменений", "Historique des modifications")

internal fun MainActivity.unread_changes(): List<ChangeEntry> {
	val key = history_key(settings(this))
	val seen = preferences(this).getLong("$key:seen", 0L)
	return read_history(this, key).takeWhile { it.sync > seen }
}

internal fun MainActivity.show_history() {
	val key = history_key(settings(this))
	val seen = preferences(this).getLong("$key:seen", 0L)
	val entries = read_history(this, key)
	val (dialog, panel) = makeup_dialog(history_label())
	if (entries.isEmpty()) panel.addView(text(tr(this, "No changes recorded yet", "Изменений пока нет", "Aucune modification enregistrée"), 14f, muted))
	else if (entries.first().sync > seen) {
		panel.addView(command(tr(this, "Mark all as read", "Отметить всё прочитанным", "Tout marquer comme lu")) {
			preferences(this).edit().putLong("$key:seen", entries.first().sync).apply()
			dialog.dismiss()
			render_schedule()
		})
	}
	var last = -1L
	for (entry in entries) {
		if (entry.sync != last) {
			last = entry.sync
			panel.addView(settings_label(entry.stamp + " MSK"))
		}
		panel.addView(browse_field(entry.change.summary(this)) {
			dialog.dismiss()
			change_date(entry.change.target.date)
		}.apply {
			setSingleLine(false)
			setTextColor(if (entry.sync > seen) palette.accent else palette.primary)
		})
	}
	show_makeup_dialog(dialog, panel)
}
