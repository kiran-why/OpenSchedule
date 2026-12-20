package org.example.rsreuwidget.ui

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.net.Uri
import android.provider.OpenableColumns
import android.view.Gravity
import android.widget.EditText
import android.widget.Toast
import org.example.rsreuwidget.MainActivity
import org.example.rsreuwidget.schedule.*
import org.example.rsreuwidget.schedule.sources.rsreu.BrowseMode
import org.example.rsreuwidget.settings.settings
import org.example.rsreuwidget.settings.display_subject
import org.example.rsreuwidget.settings.display_type
import org.example.rsreuwidget.settings.tr
import org.json.JSONArray

private const val lesson_file_request = 232

internal fun MainActivity.materials_label() = tr(this, "Notes and files", "Заметки и файлы", "Notes et fichiers")

private fun MainActivity.lesson_error() {
	Toast.makeText(this, tr(this, "Action unavailable", "Не удалось выполнить действие", "Action indisponible"), Toast.LENGTH_LONG).show()
}

internal fun MainActivity.lesson_actions(row: DatedLesson, key: String, number: Int?) {
	val lesson = row.lesson
	val title = display_subject(this, lesson.title)
	val subject = listOf(title, display_type(this, lesson.type)).filter { it.isNotBlank() }.joinToString(" / ")
	val info = listOf("${row.date} · ${lesson.time}", subject, lesson.rooms, lesson.teachers, lesson.groups, lesson.note)
		.filter { it.isNotBlank() }.joinToString("\n")
	val (dialog, panel) = makeup_dialog(title)
	panel.addView(text("${row.date} · ${lesson.time}", 13f, muted))
	fun action(label: String, run: () -> Unit) {
		panel.addView(command(label) {
			dialog.dismiss()
			runCatching(run).onFailure { lesson_error() }
		})
	}
	if (settings(this).university == "rsreu") {
		val teachers = lesson.teacher_links.distinctBy { it.id }
		val rooms = lesson.room_links.distinctBy { it.id }
		if (teachers.isNotEmpty()) action(tr(this, "Teacher schedule", "Расписание преподавателя", "Emploi du temps de l’enseignant")) {
			open_lesson_links(BrowseMode.TEACHER, teachers)
		}
		if (rooms.isNotEmpty()) action(tr(this, "Room schedule", "Расписание аудитории", "Emploi du temps de la salle")) {
			open_lesson_links(BrowseMode.ROOM, rooms)
		}
	}
	action(tr(this, "Add task", "Добавить задачу", "Ajouter une tâche")) {
		val due = lesson_interval(lesson)?.first?.toString().orEmpty()
		edit_task(read_tasks(this), null, PersonalTask("", title, row.date, "", due_time = due, due_lesson = subject))
	}
	action(tr(this, "Add make-up", "Записать отработку", "Ajouter un rattrapage")) {
		val subjects = read_makeups(this)
		val found = subjects.firstOrNull { it.title.trim().equals(lesson.title.trim(), ignoreCase = true) }
		edit_makeup_slot(subjects, found, null, lesson, number)
	}
	action(tr(this, "Personal note", "Личная заметка", "Note personnelle")) { edit_lesson_note(key) }
	action(tr(this, "Attach file", "Прикрепить файл", "Joindre un fichier")) { attach_file(key) }
	if (!lesson_materials(this, key).empty) action(materials_label()) { show_materials(key) }
	action(tr(this, "Copy class", "Скопировать пару", "Copier le cours")) {
		getSystemService(ClipboardManager::class.java)?.setPrimaryClip(ClipData.newPlainText(title, info))
	}
	action(tr(this, "Share class", "Поделиться парой", "Partager le cours")) {
		val send = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, info)
		startActivity(Intent.createChooser(send, title))
	}
	show_makeup_dialog(dialog, panel)
}

private fun MainActivity.edit_lesson_note(key: String) {
	val (dialog, panel) = makeup_dialog(tr(this, "Personal note", "Личная заметка", "Note personnelle"))
	val field = EditText(this).apply {
		setText(lesson_materials(this@edit_lesson_note, key).note)
		setTextColor(palette.primary)
		typeface = display_font
		gravity = Gravity.TOP
		setSingleLine(false)
		minLines = 4
		maxLines = 10
		if (palette.artwork != null) {
			hint = tr(context, "Write a note…", "Введите заметку…", "Écrivez une note…")
			style_input(this)
			setPadding(dp(14), dp(12), dp(14), dp(12))
		}
	}
	panel.addView(field)
	if (palette.artwork != null)
		panel.addView(command(tr(this, "Cancel", "Отмена", "Annuler")) { dialog.dismiss() })
	val save = command(tr(this, "Save", "Сохранить", "Enregistrer")) {
		save_materials(this, key, lesson_materials(this, key).copy(note = field.text.toString().trim()))
		dialog.dismiss()
		render_schedule()
	}
	if (palette.artwork != null) {
		save.isActivated = true
		save.setTypeface(display_font, android.graphics.Typeface.BOLD)
		save.setTextColor(palette.on_selected)
	}
	panel.addView(save)
	show_makeup_dialog(dialog, panel)
}

private fun MainActivity.attach_file(key: String) {
	val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("*/*")
		.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
	pending_lesson = key
	try {
		startActivityForResult(intent, lesson_file_request)
	} catch (_: android.content.ActivityNotFoundException) {
		pending_lesson = null
		lesson_error()
	}
}

internal fun finish_lesson_file(activity: MainActivity, request: Int, result: Int, data: Intent?) {
	if (request != lesson_file_request) return
	val key = activity.pending_lesson ?: return
	activity.pending_lesson = null
	if (result != Activity.RESULT_OK) return
	val uri = data?.data?.takeIf { it.scheme == "content" } ?: return activity.lesson_error()
	val context = activity.applicationContext
	activity.campus.executor.execute {
		val saved = runCatching {
			val resolver = context.contentResolver
			val name = resolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
				if (it.moveToFirst()) it.getString(0) else null
			} ?: uri.lastPathSegment ?: "File"
			resolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
			name
		}
		activity.runOnUiThread {
			if (saved.isSuccess) {
				val old = lesson_materials(context, key)
				save_materials(context, key, old.copy(files = old.files + (uri.toString() to saved.getOrThrow())))
			}
			if (activity.isDestroyed || activity.isFinishing) return@runOnUiThread
			if (saved.isFailure) activity.lesson_error()
			else if (activity.foreground && !activity.settings_open && activity.terminal_screen == null) activity.render_schedule()
		}
	}
}

internal fun MainActivity.show_materials(key: String) {
	val entry = lesson_materials(this, key)
	val (dialog, panel) = makeup_dialog(JSONArray(key).getString(2))
	if (entry.note.isNotBlank()) panel.addView(text(entry.note, 15f))
	panel.addView(command(tr(this, "Personal note", "Личная заметка", "Note personnelle")) {
		dialog.dismiss()
		edit_lesson_note(key)
	})
	for ((value, name) in entry.files) {
		val uri = Uri.parse(value)
		panel.addView(browse_field(name) {
			runCatching {
				startActivity(Intent(Intent.ACTION_VIEW).setDataAndType(uri, contentResolver.getType(uri) ?: "*/*")
					.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION))
			}.onFailure { lesson_error() }
		})
		panel.addView(command(tr(this, "Detach", "Открепить", "Détacher")) {
			val old = lesson_materials(this, key)
			save_materials(this, key, old.copy(files = old.files - value))
			release_unused_document(this, value)
			dialog.dismiss()
			render_schedule()
		})
	}
	panel.addView(command(tr(this, "Attach file", "Прикрепить файл", "Joindre un fichier")) {
		dialog.dismiss()
		attach_file(key)
	})
	show_makeup_dialog(dialog, panel)
}

// Keep cancelled classes and dates outside the cache accessible.
internal fun MainActivity.materials_archive() {
	val (dialog, panel) = makeup_dialog(materials_label())
	for (key in material_keys(this).sortedDescending()) {
		val row = JSONArray(key)
		val label = listOf(row.getString(0), row.getString(1), row.getString(2), row.optString(5), row.optString(6))
		panel.addView(browse_field(label.filter { it.isNotBlank() }.joinToString(" · ")) {
			dialog.dismiss()
			show_materials(key)
		})
	}
	show_makeup_dialog(dialog, panel)
}
