package org.example.rsreuwidget.ui

import org.example.rsreuwidget.MainActivity
import org.example.rsreuwidget.settings.tr

internal fun MainActivity.render_campus_directory() {
	section_gap(24)
	content.addView(text(tr(this, "Campus map", "Карта РГРТУ", "Plan du campus"), 20f).apply { gravity = android.view.Gravity.CENTER })
	section_gap(12)
	content.addView(text(tr(this, "Development temporarily paused", "Работа над картой временно приостановлена", "Développement temporairement suspendu"), 16f).apply { gravity = android.view.Gravity.CENTER })
	section_gap(8)
	content.addView(text(tr(this, "This section will return when verified campus plans are available.", "Вернёмся к этому разделу, когда будут доступны проверенные планы университета.", "Cette rubrique reviendra lorsque les plans vérifiés seront disponibles."), 14f, muted).apply { gravity = android.view.Gravity.CENTER })
}
