package org.example.rsreuwidget.ui

import android.content.Context
import org.example.rsreuwidget.R
import org.example.rsreuwidget.settings.preferences
import org.example.rsreuwidget.themes.ScheduleTheme

internal enum class IconStyle { PIXEL, CLASSIC, THEME }



internal fun icon_style(context: Context, theme: ScheduleTheme): IconStyle {
	val prefs = preferences(context)
	if (theme.artwork != null)
		return when (prefs.getString(theme.icon_key, null)) {
			"pixel" -> IconStyle.PIXEL
			"classic" -> IconStyle.CLASSIC
			else -> IconStyle.THEME
		}

	val pixel = if (theme == ScheduleTheme.RSREU) prefs.getBoolean("rsreu_pixel_icons", false)
		else prefs.getBoolean("student_menu_icons", true)
	return if (pixel) IconStyle.PIXEL else IconStyle.CLASSIC
}



internal fun ScheduleTheme.art_icon(resource: Int): Int {
	if (this == ScheduleTheme.HIGAN) return when (resource) {
		R.drawable.navigation_groups -> R.drawable.higan_groups
		R.drawable.navigation_teachers -> R.drawable.higan_teachers
		R.drawable.navigation_rooms -> R.drawable.higan_rooms
		R.drawable.navigation_attestation -> R.drawable.higan_gradebook
		R.drawable.navigation_library -> R.drawable.higan_library
		R.drawable.navigation_contacts -> R.drawable.higan_contacts
		R.drawable.navigation_map -> R.drawable.higan_map
		R.drawable.navigation_makeups -> R.drawable.higan_makeups
		R.drawable.navigation_tasks -> R.drawable.higan_tasks
		R.drawable.navigation_qa -> R.drawable.higan_qa
		R.drawable.navigation_settings -> R.drawable.higan_settings
		R.drawable.navigation_menu -> R.drawable.higan_menu
		R.drawable.navigation_refresh -> R.drawable.higan_refresh
		R.drawable.schedule_today -> R.drawable.higan_today
		R.drawable.schedule_source -> R.drawable.higan_source
		R.drawable.navigation_exit -> R.drawable.higan_exit
		R.drawable.pixel_action_plus -> R.drawable.higan_add
		R.drawable.makeup_delete -> R.drawable.higan_close
		R.drawable.action_overflow -> R.drawable.higan_more
		R.drawable.makeup_edit -> R.drawable.higan_edit
		R.drawable.favorite_small -> R.drawable.higan_favorite
		R.drawable.favorite_small_filled -> R.drawable.higan_starred
		R.drawable.material_open -> R.drawable.higan_open
		R.drawable.task_check -> R.drawable.higan_check
		else -> resource
	}
	if (noctiflora) return when (resource) {
		R.drawable.navigation_groups -> if (light_system_bars) R.drawable.ink_groups else R.drawable.petal_groups
		R.drawable.navigation_teachers -> if (light_system_bars) R.drawable.ink_teachers else R.drawable.petal_teachers
		R.drawable.navigation_rooms -> if (light_system_bars) R.drawable.ink_rooms else R.drawable.petal_rooms
		R.drawable.navigation_attestation -> if (light_system_bars) R.drawable.ink_gradebook else R.drawable.petal_gradebook
		R.drawable.navigation_library -> if (light_system_bars) R.drawable.ink_library else R.drawable.petal_library
		R.drawable.navigation_contacts -> if (light_system_bars) R.drawable.ink_contacts else R.drawable.petal_contacts
		R.drawable.navigation_map -> if (light_system_bars) R.drawable.ink_map else R.drawable.petal_map
		R.drawable.navigation_makeups -> if (light_system_bars) R.drawable.ink_makeups else R.drawable.petal_makeups
		R.drawable.navigation_tasks -> if (light_system_bars) R.drawable.ink_tasks else R.drawable.petal_tasks
		R.drawable.navigation_qa -> if (light_system_bars) R.drawable.ink_qa else R.drawable.petal_qa
		R.drawable.navigation_settings -> if (light_system_bars) R.drawable.ink_settings else R.drawable.petal_settings
		R.drawable.navigation_menu -> if (light_system_bars) R.drawable.ink_menu else R.drawable.petal_menu
		R.drawable.navigation_refresh -> if (light_system_bars) R.drawable.ink_refresh else R.drawable.petal_refresh
		R.drawable.schedule_today -> if (light_system_bars) R.drawable.ink_today else R.drawable.petal_today
		R.drawable.schedule_source -> if (light_system_bars) R.drawable.ink_source else R.drawable.petal_source
		R.drawable.navigation_exit -> if (light_system_bars) R.drawable.ink_exit else R.drawable.petal_exit
		R.drawable.pixel_action_plus -> if (light_system_bars) R.drawable.ink_add else R.drawable.petal_add
		R.drawable.makeup_delete -> if (light_system_bars) R.drawable.ink_close else R.drawable.petal_close
		R.drawable.action_overflow -> if (light_system_bars) R.drawable.ink_more else R.drawable.petal_more
		R.drawable.makeup_edit -> if (light_system_bars) R.drawable.ink_edit else R.drawable.petal_edit
		R.drawable.favorite_small -> if (light_system_bars) R.drawable.ink_favorite else R.drawable.petal_favorite
		R.drawable.favorite_small_filled -> if (light_system_bars) R.drawable.ink_starred else R.drawable.petal_starred
		R.drawable.material_open -> if (light_system_bars) R.drawable.ink_open else R.drawable.petal_open
		R.drawable.task_check -> if (light_system_bars) R.drawable.ink_check else R.drawable.petal_check
		else -> resource
	}
	val wired = this == ScheduleTheme.LAIN
	if (!wired && this != ScheduleTheme.ATHEISM) return resource

	return when (resource) {
		R.drawable.navigation_groups -> if (wired) R.drawable.wired_groups else R.drawable.aureole_groups
		R.drawable.navigation_teachers -> if (wired) R.drawable.wired_teachers else R.drawable.aureole_teachers
		R.drawable.navigation_rooms -> if (wired) R.drawable.wired_rooms else R.drawable.aureole_rooms
		R.drawable.navigation_attestation -> if (wired) R.drawable.wired_gradebook else R.drawable.aureole_gradebook
		R.drawable.navigation_library -> if (wired) R.drawable.wired_library else R.drawable.aureole_library
		R.drawable.navigation_contacts -> if (wired) R.drawable.wired_contacts else R.drawable.aureole_contacts
		R.drawable.navigation_map -> if (wired) R.drawable.wired_map else R.drawable.aureole_map
		R.drawable.navigation_makeups -> if (wired) R.drawable.wired_makeups else R.drawable.aureole_makeups
		R.drawable.navigation_tasks -> if (wired) R.drawable.wired_tasks else R.drawable.aureole_tasks
		R.drawable.navigation_qa -> if (wired) R.drawable.wired_qa else R.drawable.aureole_qa
		R.drawable.navigation_settings -> if (wired) R.drawable.wired_settings else R.drawable.aureole_settings
		R.drawable.navigation_menu -> if (wired) R.drawable.wired_menu else R.drawable.aureole_menu
		R.drawable.navigation_refresh -> if (wired) R.drawable.wired_refresh else R.drawable.aureole_refresh
		R.drawable.schedule_today -> if (wired) R.drawable.wired_today else R.drawable.aureole_today
		R.drawable.schedule_source -> if (wired) R.drawable.wired_source else R.drawable.aureole_source
		R.drawable.navigation_exit -> if (wired) R.drawable.wired_exit else R.drawable.aureole_exit
		R.drawable.pixel_action_plus -> if (wired) R.drawable.wired_add else R.drawable.aureole_add
		R.drawable.makeup_delete -> if (wired) R.drawable.wired_close else R.drawable.aureole_close
		R.drawable.action_overflow -> if (wired) R.drawable.wired_more else R.drawable.aureole_more
		R.drawable.makeup_edit -> if (wired) R.drawable.wired_edit else R.drawable.aureole_edit
		R.drawable.favorite_small -> if (wired) R.drawable.wired_favorite else R.drawable.aureole_favorite
		R.drawable.favorite_small_filled -> if (wired) R.drawable.wired_starred else R.drawable.aureole_starred
		R.drawable.material_open -> if (wired) R.drawable.wired_open else R.drawable.aureole_open
		R.drawable.task_check -> if (wired) R.drawable.wired_check else R.drawable.aureole_check
		else -> resource
	}
}
