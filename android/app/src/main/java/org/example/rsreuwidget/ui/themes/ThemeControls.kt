package org.example.rsreuwidget.ui

import android.graphics.Canvas
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PixelFormat
import android.graphics.Rect
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.widget.TextView
import org.example.rsreuwidget.MainActivity
import org.example.rsreuwidget.settings.typography_scale
import org.example.rsreuwidget.themes.ScheduleTheme

internal fun MainActivity.theme_control(quiet: Boolean = false): Drawable? =
	when {
		palette.artwork == null -> null
		quiet -> ThemeControl(palette, resources, quiet = true, button_fill = org.example.rsreuwidget.settings.button_opacity(this))
		else -> art_control()
	}


internal fun MainActivity.style_heading(view: TextView, size: Float) {
	if (palette.artwork == null) return
	val face = display_font
	view.setTypeface(face, Typeface.BOLD)
	view.textSize = size * typography_scale(this, face)
	view.letterSpacing = if (palette == ScheduleTheme.LAIN) 0.045f else 0.015f
}



internal fun MainActivity.theme_window(): Drawable =
	ThemeControl(palette, resources, false, window = true)



// Keep the ornament inside the existing hit area. Build paths only when the view changes size.
internal class ThemeControl(private val theme: ScheduleTheme, private val resources: android.content.res.Resources,
	private val quiet: Boolean, private val window: Boolean = false, private val button_fill: Int? = null, private val lesson: Boolean = false) : Drawable() {
	override fun getPadding(padding: Rect): Boolean {
		if (!window) return false
		val pad = (unit * 10).toInt()
		padding.set(pad, pad, pad, pad)
		return true
	}


	private val highlight = if (button_fill != null) theme.control_highlight() else theme.selected
	private val wired = theme == ScheduleTheme.LAIN
	private val unit = resources.displayMetrics.density
	private val kyouran = if (theme == ScheduleTheme.HIGAN) KyouranFrame(resources) else null
	private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
	private val panel = Path()
	private val detail = Path()
	private val frame = Path()
	private val marks = Path()
	private val signal = Path()
	private var compact = false
	private var opacity = 255
	private var enabled = true
	private var selected = false
	private var highlighted = false

	override fun isStateful() = true



	override fun onStateChange(state: IntArray): Boolean {
		enabled = android.R.attr.state_enabled in state
		selected = android.R.attr.state_selected in state || android.R.attr.state_checked in state ||
			button_fill != null && android.R.attr.state_activated in state
		highlighted = android.R.attr.state_pressed in state || android.R.attr.state_focused in state
		invalidateSelf()
		return true
	}



	private fun cables(width: Float, height: Float) {
		val span = width - 8f
		val slack = (span / 27f).coerceIn(2.4f, 4.5f)
		val right = width - 4f
		val bottom = height - 4f
		panel.moveTo(4f, 3f)
		panel.quadTo(width * .42f, 3f + slack * 1.9f, right, 3f)
		panel.lineTo(right, bottom)
		panel.quadTo(width * .58f, bottom + 3f, 4f, bottom)
		panel.close()
		frame.moveTo(4f, 3f)
		frame.quadTo(width * 0.42f, 3f + slack * 1.9f, right, 3f)
		frame.moveTo(4f, bottom)
		frame.quadTo(width * 0.58f, bottom + 3f, right, bottom)
		detail.moveTo(4f, 5f)
		detail.cubicTo(span * 0.24f, -2f, width * 0.76f, 9f, right, 3f)
		detail.moveTo(4f, bottom + 1f)
		detail.quadTo(width * 0.35f, bottom - slack, right, bottom + 1f)

		for (side in floatArrayOf(1f, -1f)) {
			val x = if (side > 0) 4f else right
			frame.moveTo(x, 2f)
			frame.lineTo(x - side, bottom + 2f)
			detail.moveTo(x, 4f)
			detail.cubicTo(x - 5f * side, height * .32f, x + 3f * side, height * .66f, x - side, bottom)
			for (y in floatArrayOf(4f, bottom)) {
				marks.addRect(x - 2f, y - .8f, x + 2f, y + .8f, Path.Direction.CW)
				detail.moveTo(x - 1.8f, y + 1.6f)
				detail.lineTo(x + 1.8f, y + 1.6f)
			}
		}

		if (span > 66f) {
			detail.moveTo(4f, 3f)
			detail.quadTo(13f, 10f, 29f, 4f)
			detail.moveTo(11f, bottom)
			detail.quadTo(19f, bottom - 6f, 28f, bottom)
			detail.moveTo(right - 27f, bottom)
			detail.quadTo(right - 20f, bottom + 5f, right, bottom - 2f)
			detail.moveTo(right - 23f, 4f)
			detail.cubicTo(right - 19f, 12f, right - 9f, 9f, right - 10f, 4f)
			marks.addRect(right - 13f, 2f, right - 11f, 6f, Path.Direction.CW)
		}
	}



	private fun floral(width: Float, height: Float) {
		val end = width - 3f
		val bottom = height - 4f
		val r = minOf(9f, (height - 8f) / 2, (width - 6f) / 2)
		panel.addRoundRect(3f, 4f, end, bottom, r, r, Path.Direction.CW)
		frame.addPath(panel)
		// Mirrored lily sprays. The tendril returns to the border before the caption.
		for (side in floatArrayOf(1f, -1f)) {
			val x = if (side > 0) 6f else width - 6f
			val y = if (side > 0) 7f else height - 7f
			fun petal(dx: Float, dy: Float, bend: Float) {
				val u = x + dx * side
				val v = y + dy * side
				detail.moveTo(x, y)
				detail.quadTo((x + u) / 2 - dy * bend * side, (y + v) / 2 + dx * bend * side, u, v)
				detail.quadTo((x + u) / 2 + dy * bend * side, (y + v) / 2 - dx * bend * side, x, y)
			}
			marks.addCircle(x, y, 1.25f, Path.Direction.CW)
			petal(-4.6f, -5.6f, .32f)
			if (width < 64f) continue
			petal(6f, -6f, .27f)
			petal(-4.8f, 7.2f, .25f)
			detail.moveTo(x, y)
			detail.cubicTo(x + 14f * side, y + 4f * side, x + 15f * side, y - 10f * side, x + 32f * side, y - 3f * side)
			marks.addCircle(x + 15f * side, y + .5f * side, .85f, Path.Direction.CW)
		}
	}


	// A single closed outline with a recessed crown. No overlapping corner strokes.
	private fun sanctuary(width: Float, height: Float) {
		val right = width - 3f
		val bottom = height - 4f
		val center = width / 2f
		val cut = minOf(6f, width / 7f, height / 6f)
		val crown = width >= 64f
		val top = if (crown) 6f else 4f
		panel.moveTo(3f + cut, top)
		panel.lineTo(right - cut, top)
		panel.lineTo(right, top + cut)
		panel.lineTo(right, bottom - cut)
		panel.lineTo(right - cut, bottom)
		panel.lineTo(3f + cut, bottom)
		panel.lineTo(3f, bottom - cut)
		panel.lineTo(3f, top + cut)
		panel.close()
		if (!crown) {
			frame.addPath(panel)
			return
		}

		frame.moveTo(center + 11f, top)
		frame.lineTo(right - cut, top)
		frame.lineTo(right, top + cut)
		frame.lineTo(right, bottom - cut)
		frame.lineTo(right - cut, bottom)
		frame.lineTo(3f + cut, bottom)
		frame.lineTo(3f, bottom - cut)
		frame.lineTo(3f, top + cut)
		frame.lineTo(3f + cut, top)
		frame.lineTo(center - 11f, top)
		signal.moveTo(center - 9f, 8f)
		signal.cubicTo(center - 4f, 7f, center - 4f, 1f, center + 8f, 3.7f)
		signal.quadTo(center + 2f, 11f, center - 9f, 8f)
		signal.close()
		marks.moveTo(center - 2f, 8f)
		marks.quadTo(center - 2f, 5f, center + 2f, 4f)
		marks.quadTo(center + 2f, 7f, center - 2f, 8f)
		marks.close()
		detail.moveTo(center - 10f, 6f)
		detail.quadTo(center - 3f, -1f, center + 4f, 2f)
		detail.moveTo(center - 5f, 10f)
		detail.quadTo(center + 3f, 11f, center + 10f, 5f)
		for (i in -1..1) {
			val x = center + 4f * i
			detail.moveTo(x, 3f)
			detail.lineTo(x + i, .6f)
		}
	}



	override fun onBoundsChange(bounds: Rect) {
		panel.rewind()
		frame.rewind()
		detail.rewind()
		marks.rewind()
		signal.rewind()
		val width = bounds.width() / unit
		val height = bounds.height() / unit

		if (width < 20f || height < 20f) return

		compact = !window && !quiet && width <= 52f && height <= 52f
		when {
			kyouran != null -> kyouran.layout(bounds, width, height, panel)
			theme.noctiflora -> floral(width, height)
			wired -> cables(width, height)
			else -> sanctuary(width, height)
		}
	}



	override fun draw(canvas: Canvas) {
		val active = enabled && (selected || highlighted)
		if (panel.isEmpty || quiet && !active) return

		val alpha = if (enabled) opacity else opacity / 3
		val ink = if (wired) theme.muted else theme.accent
		val paper = when {
			active && highlighted -> highlight
			active -> theme.selected
			lesson -> theme.background
			else -> theme.surface
		}
		canvas.save()
		canvas.translate(bounds.left.toFloat(), bounds.top.toFloat())
		if (compact && kyouran == null) canvas.scale(.82f, .82f, bounds.width() / 2f, bounds.height() / 2f)
		canvas.scale(unit, unit)
		paint.style = Paint.Style.FILL
		paint.color = paper
		paint.alpha = when {
			button_fill != null -> alpha * button_fill / 100
			active || window -> alpha
			else -> alpha * 3 / 4
		}
		canvas.drawPath(panel, paint)
		if (kyouran != null) {
			canvas.restore()
			kyouran.draw(canvas, if (active) alpha else alpha * 4 / 5)
			return
		}

		paint.style = Paint.Style.STROKE
		paint.strokeWidth = if (button_fill != null && highlighted) 2f else if (active) 1.25f else .85f
		paint.color = if (highlighted) theme.primary else if (active) theme.accent else ink
		paint.alpha = if (active) alpha else alpha * 3 / 4
		canvas.drawPath(frame, paint)
		paint.strokeWidth = if (active) .85f else .6f
		canvas.drawPath(detail, paint)
		if (!wired && !signal.isEmpty) {
			paint.style = Paint.Style.FILL
			paint.color = paper
			paint.alpha = alpha
			canvas.drawPath(signal, paint)
			paint.style = Paint.Style.STROKE
			paint.color = theme.accent
			paint.alpha = alpha
			canvas.drawPath(signal, paint)
		}

		paint.style = Paint.Style.FILL
		paint.color = if (active) theme.primary else ink
		paint.alpha = alpha
		canvas.drawPath(marks, paint)
		canvas.restore()
	}



	override fun setAlpha(alpha: Int) {
		opacity = alpha
		invalidateSelf()
	}



	override fun setColorFilter(filter: ColorFilter?) {
		paint.colorFilter = filter
		invalidateSelf()
	}



	@Suppress("OVERRIDE_DEPRECATION")
	override fun getOpacity() = PixelFormat.TRANSLUCENT
}
