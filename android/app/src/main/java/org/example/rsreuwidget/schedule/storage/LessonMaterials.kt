package org.example.rsreuwidget.schedule

import android.content.Context
import android.content.Intent
import android.net.Uri
import org.example.rsreuwidget.library.read_saved_materials
import org.json.JSONArray
import org.json.JSONObject

internal data class LessonMaterials(val note: String = "", val files: Map<String, String> = emptyMap()) {
	val empty get() = note.isBlank() && files.isEmpty()
}

internal fun material_key(scope: String, row: DatedLesson, parallel: Boolean): String {
	val lesson = row.lesson
	return JSONArray(listOf(row.date.toString(), lesson.time, lesson.title, lesson.type, scope,
		if (parallel) lesson.teachers else "", if (parallel) lesson.rooms else "", lesson.groups)).toString()
}

private fun store(context: Context) = context.getSharedPreferences("lesson_materials", Context.MODE_PRIVATE)

internal fun material_keys(context: Context) = store(context).all.keys

internal fun lesson_materials(context: Context, key: String): LessonMaterials {
	val raw = store(context).getString(key, null) ?: return LessonMaterials()
	val data = JSONObject(raw)
	val files = data.getJSONObject("files")
	return LessonMaterials(data.optString("note"), files.keys().asSequence().associateWith { files.getString(it) })
}

internal fun save_materials(context: Context, key: String, data: LessonMaterials) {
	val editor = store(context).edit()
	if (data.empty) editor.remove(key)
	else editor.putString(key, JSONObject().put("note", data.note).put("files", JSONObject(data.files)).toString())
	editor.apply()
}

// Android shares one persisted grant for a URI across the entire application.
internal fun release_unused_document(context: Context, uri: String) {
	runCatching {
		if (read_saved_materials(context).any { it.uri == uri }) return
		if (material_keys(context).any { uri in lesson_materials(context, it).files }) return
		context.contentResolver.releasePersistableUriPermission(Uri.parse(uri), Intent.FLAG_GRANT_READ_URI_PERMISSION)
	}
}
