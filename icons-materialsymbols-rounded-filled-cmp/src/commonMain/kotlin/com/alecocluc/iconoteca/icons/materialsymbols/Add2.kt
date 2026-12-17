package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Add2: ImageVector
    get() {
        if (_Add2 != null) {
            return _Add2!!
        }
        _Add2 = ImageVector.Builder(
            name = "Add2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.5f, 831.37f)
                quadTo(450f, 822.75f, 450f, 810f)
                lineTo(450f, 510f)
                lineTo(150f, 510f)
                quadTo(137.25f, 510f, 128.63f, 501.32f)
                quadTo(120f, 492.65f, 120f, 479.82f)
                quadTo(120f, 467f, 128.63f, 458.5f)
                quadTo(137.25f, 450f, 150f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 150f)
                quadTo(450f, 137.25f, 458.68f, 128.62f)
                quadTo(467.35f, 120f, 480.18f, 120f)
                quadTo(493f, 120f, 501.5f, 128.62f)
                quadTo(510f, 137.25f, 510f, 150f)
                lineTo(510f, 450f)
                lineTo(810f, 450f)
                quadTo(822.75f, 450f, 831.38f, 458.68f)
                quadTo(840f, 467.35f, 840f, 480.18f)
                quadTo(840f, 493f, 831.38f, 501.5f)
                quadTo(822.75f, 510f, 810f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 810f)
                quadTo(510f, 822.75f, 501.32f, 831.37f)
                quadTo(492.65f, 840f, 479.82f, 840f)
                quadTo(467f, 840f, 458.5f, 831.37f)
                close()
            }
        }.build()
        return _Add2!!
    }

@Suppress("ObjectPropertyName")
private var _Add2: ImageVector? = null
