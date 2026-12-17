package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HorizontalSplit: ImageVector
    get() {
        if (_HorizontalSplit != null) {
            return _HorizontalSplit!!
        }
        _HorizontalSplit = ImageVector.Builder(
            name = "HorizontalSplit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 760f)
                quadTo(137.25f, 760f, 128.63f, 751.37f)
                quadTo(120f, 742.75f, 120f, 730f)
                lineTo(120f, 470f)
                quadTo(120f, 457.25f, 128.63f, 448.62f)
                quadTo(137.25f, 440f, 150f, 440f)
                lineTo(810f, 440f)
                quadTo(822.75f, 440f, 831.38f, 448.62f)
                quadTo(840f, 457.25f, 840f, 470f)
                lineTo(840f, 730f)
                quadTo(840f, 742.75f, 831.38f, 751.37f)
                quadTo(822.75f, 760f, 810f, 760f)
                lineTo(150f, 760f)
                close()
                moveTo(150f, 380f)
                quadTo(137.25f, 380f, 128.63f, 371.32f)
                quadTo(120f, 362.65f, 120f, 349.82f)
                quadTo(120f, 337f, 128.63f, 328.5f)
                quadTo(137.25f, 320f, 150f, 320f)
                lineTo(810f, 320f)
                quadTo(822.75f, 320f, 831.38f, 328.68f)
                quadTo(840f, 337.35f, 840f, 350.18f)
                quadTo(840f, 363f, 831.38f, 371.5f)
                quadTo(822.75f, 380f, 810f, 380f)
                lineTo(150f, 380f)
                close()
                moveTo(150f, 260f)
                quadTo(137.25f, 260f, 128.63f, 251.32f)
                quadTo(120f, 242.65f, 120f, 229.82f)
                quadTo(120f, 217f, 128.63f, 208.5f)
                quadTo(137.25f, 200f, 150f, 200f)
                lineTo(810f, 200f)
                quadTo(822.75f, 200f, 831.38f, 208.68f)
                quadTo(840f, 217.35f, 840f, 230.18f)
                quadTo(840f, 243f, 831.38f, 251.5f)
                quadTo(822.75f, 260f, 810f, 260f)
                lineTo(150f, 260f)
                close()
            }
        }.build()
        return _HorizontalSplit!!
    }

@Suppress("ObjectPropertyName")
private var _HorizontalSplit: ImageVector? = null
