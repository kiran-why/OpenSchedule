package org.example.rsreuwidget.schedule

private val credit_badge = Regex("""(?:диф{1,2}(?:еренцированный)?\.?\s*)?зач(?:[её]т)?\.?(?:\s*(?:с\s*оценкой|с\s*оц\.?|\(с оценкой\)))?""", RegexOption.IGNORE_CASE)



// Cached weeks may still contain the original RSREU badge instead of a type ID.
internal fun lesson_kind(value: String): String {
	return when (val badge = value.trim()) {
		"Лек." -> "LECTURE"
		"Лаб." -> "LAB"
		"Упр." -> "PRACTICE"
		"", "LECTURE", "LAB", "PRACTICE", "MAKEUP", "CREDIT" -> badge
		else -> if (credit_badge.matches(badge.replace('\u00a0', ' '))) "CREDIT" else badge
	}
}
