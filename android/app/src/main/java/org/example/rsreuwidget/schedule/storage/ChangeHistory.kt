package org.example.rsreuwidget.schedule

import android.content.Context
import org.example.rsreuwidget.settings.Settings
import org.example.rsreuwidget.settings.display_subject
import org.example.rsreuwidget.settings.display_type
import org.example.rsreuwidget.settings.preferences
import org.example.rsreuwidget.settings.tr
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.time.format.DateTimeFormatter

internal data class ChangeEntry(val sync: Long, val stamp: String, val change: LessonChange)

internal fun history_key(config: Settings) = "history:" + week_key(config, today()).substringBeforeLast(':')

private fun dated_lesson(date: LocalDate, item: JSONObject) = DatedLesson(date, Lesson(
	item.getString("time"), item.getString("title"), item.getString("type"),
	item.getString("rooms"), item.getString("teachers"), item.optString("note")))

internal fun cached_lessons(data: JSONObject, week: LocalDate): List<DatedLesson> {
	val days = data.getJSONArray("days")
	require(days.length() == 7)
	return (0..6).flatMap { day ->
		val rows = days.getJSONArray(day)
		val date = week.plusDays(day.toLong())
		List(rows.length()) { dated_lesson(date, rows.getJSONObject(it)) }
	}
}

private fun DatedLesson.json() = JSONObject().put("date", date.toString()).put("title", lesson.title)
	.put("time", lesson.time).put("type", lesson.type).put("rooms", lesson.rooms)
	.put("teachers", lesson.teachers).put("note", lesson.note)

internal fun history_json(entries: List<ChangeEntry>): String {
	val array = JSONArray()
	for (row in entries.take(100)) {
		array.put(JSONObject().put("sync", row.sync).put("stamp", row.stamp)
			.put("old", row.change.before?.json()).put("new", row.change.after?.json()))
	}
	return array.toString()
}

internal fun read_history(context: Context, key: String): List<ChangeEntry> {
	val saved = preferences(context).getString(key, null) ?: return emptyList()
	val rows = runCatching { JSONArray(saved) }.getOrNull() ?: return emptyList()
	return (0 until rows.length()).mapNotNull { i ->
		runCatching {
			val row = rows.getJSONObject(i)
			fun side(name: String) = row.optJSONObject(name)?.let { dated_lesson(LocalDate.parse(it.getString("date")), it) }
			val change = LessonChange(side("old"), side("new"))
			require(change.before != null || change.after != null)
			ChangeEntry(row.getLong("sync"), row.getString("stamp"), change)
		}.getOrNull()
	}
}

internal fun LessonChange.summary(context: Context): String {
	val old = before?.lesson
	val new = after?.lesson
	val lesson = target.lesson
	val title = display_subject(context, lesson.title)
	val date = target.date.format(DateTimeFormatter.ofPattern("dd.MM"))
	val kind = display_type(context, lesson.type)
	val fields = mutableListOf<String>()
	fun difference(label: String, a: String, b: String) {
		if (a != b) fields.add("$label  ${a.ifBlank { "—" }} → ${b.ifBlank { "—" }}")
	}
	if (old == null || new == null) {
		val action = if (old == null) tr(context, "Added", "Добавлено", "Ajouté")
			else tr(context, "Cancelled", "Отменено", "Annulé")
		return listOf(action, date, lesson.time, title, kind, lesson.rooms, lesson.teachers)
			.filter { it.isNotBlank() }.joinToString(" · ")
	}
	difference(tr(context, "Date", "Дата", "Date"), before.date.toString(), after.date.toString())
	difference(tr(context, "Time", "Время", "Horaire"), old.time, new.time)
	difference(tr(context, "Type", "Тип", "Type"), display_type(context, old.type), kind)
	difference(tr(context, "Room", "Аудитория", "Salle"), old.rooms, new.rooms)
	difference(tr(context, "Teacher", "Преподаватель", "Enseignant"), old.teachers, new.teachers)
	difference(tr(context, "Note", "Примечание", "Note"), old.note, new.note)
	return (listOf("$date · ${lesson.time} · $title") + fields).joinToString("\n")
}
