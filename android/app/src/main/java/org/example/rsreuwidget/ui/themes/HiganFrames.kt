package org.example.rsreuwidget.ui

import android.content.res.Resources
import android.graphics.Canvas
import android.graphics.Path
import android.graphics.Rect
import android.graphics.drawable.Drawable
import org.example.rsreuwidget.R

// The two horizontal stretch areas preserve the tips and the central motif.
internal class KyouranFrame(private val resources: Resources) {
	private var resource = 0
	private var stencil: Drawable? = null

	fun layout(bounds: Rect, width: Float, height: Float, panel: Path) {
		val small = width < 108f && height < 80f
		val id = if (small) R.drawable.ky_fine_filament_small else R.drawable.ky_fine_filament
		if (resource != id) {
			stencil = resources.getDrawable(id, null).mutate()
			resource = id
		}
		stencil?.bounds = bounds
		val x = if (small) width * .12f else 6f
		val y = if (small) height * .12f else 5f
		val bend = minOf(17f, height * .38f)
		panel.addRoundRect(x, y, width - x, height - y, bend, bend, Path.Direction.CW)
	}

	fun draw(canvas: Canvas, alpha: Int) {
		val border = stencil ?: return
		if (border.alpha != alpha) border.alpha = alpha
		border.draw(canvas)
	}
}
