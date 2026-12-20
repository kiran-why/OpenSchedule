package org.example.rsreuwidget.schedule

import java.time.LocalDate

internal data class DatedLesson(val date: LocalDate, val lesson: Lesson)
internal data class LessonChange(val before: DatedLesson?, val after: DatedLesson?) {
	val target get() = after ?: requireNotNull(before)
}

internal fun lesson_changes(previous: List<DatedLesson>, current: List<DatedLesson>): List<LessonChange> {
	val remaining = current.toMutableList()
	val removed = previous.filterNot { remaining.remove(it) }.toMutableList()
	val changes = mutableListOf<LessonChange>()

	// Source rows have no stable ID. Only pair unambiguous matches, most specific first.
	fun match(same: (DatedLesson, DatedLesson) -> Boolean) {
		val iterator = removed.iterator()
		while (iterator.hasNext()) {
			val old = iterator.next()
			val new = remaining.singleOrNull { same(old, it) } ?: continue
			if (removed.count { same(it, new) } != 1) continue
			changes.add(LessonChange(old, new))
			iterator.remove()
			remaining.remove(new)
		}
	}
	fun subject(a: DatedLesson, b: DatedLesson) =
		a.lesson.title.isNotBlank() && a.lesson.title == b.lesson.title && a.lesson.type == b.lesson.type
	match { a, b -> subject(a, b) && a.date == b.date && a.lesson.time == b.lesson.time }
	match { a, b -> a.date == b.date && a.lesson.time == b.lesson.time && a.lesson.title == b.lesson.title }
	match { a, b -> subject(a, b) && a.lesson.teachers == b.lesson.teachers && a.lesson.rooms == b.lesson.rooms }
	match { a, b -> subject(a, b) && a.date == b.date }
	match(::subject)
	removed.forEach { changes.add(LessonChange(it, null)) }
	remaining.forEach { changes.add(LessonChange(null, it)) }
	return changes.sortedWith(compareBy({ it.target.date }, { it.target.lesson.time }))
}
