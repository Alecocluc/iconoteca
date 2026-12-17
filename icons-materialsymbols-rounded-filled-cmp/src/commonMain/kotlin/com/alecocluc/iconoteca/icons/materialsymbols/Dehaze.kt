package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Dehaze: ImageVector
    get() {
        if (_Dehaze != null) {
            return _Dehaze!!
        }
        _Dehaze = ImageVector.Builder(
            name = "Dehaze",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(150f, 760f)
                quadTo(137.25f, 760f, 128.63f, 751.32f)
                quadTo(120f, 742.65f, 120f, 729.82f)
                quadTo(120f, 717f, 128.63f, 708.5f)
                quadTo(137.25f, 700f, 150f, 700f)
                lineTo(810f, 700f)
                quadTo(822.75f, 700f, 831.38f, 708.68f)
                quadTo(840f, 717.35f, 840f, 730.18f)
                quadTo(840f, 743f, 831.38f, 751.5f)
                quadTo(822.75f, 760f, 810f, 760f)
                lineTo(150f, 760f)
                close()
                moveTo(150f, 510f)
                quadTo(137.25f, 510f, 128.63f, 501.32f)
                quadTo(120f, 492.65f, 120f, 479.82f)
                quadTo(120f, 467f, 128.63f, 458.5f)
                quadTo(137.25f, 450f, 150f, 450f)
                lineTo(810f, 450f)
                quadTo(822.75f, 450f, 831.38f, 458.68f)
                quadTo(840f, 467.35f, 840f, 480.18f)
                quadTo(840f, 493f, 831.38f, 501.5f)
                quadTo(822.75f, 510f, 810f, 510f)
                lineTo(150f, 510f)
                close()
            }
        }.build()
        return _Dehaze!!
    }

@Suppress("ObjectPropertyName")
private var _Dehaze: ImageVector? = null
