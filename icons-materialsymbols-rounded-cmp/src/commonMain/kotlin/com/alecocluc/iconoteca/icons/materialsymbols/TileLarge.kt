package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TileLarge: ImageVector
    get() {
        if (_TileLarge != null) {
            return _TileLarge!!
        }
        _TileLarge = ImageVector.Builder(
            name = "TileLarge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 810f)
                lineTo(120f, 645f)
                quadTo(120f, 633f, 129f, 624f)
                quadTo(138f, 615f, 150f, 615f)
                lineTo(398f, 615f)
                quadTo(410f, 615f, 419f, 624f)
                quadTo(428f, 633f, 428f, 645f)
                lineTo(428f, 810f)
                quadTo(428f, 822.75f, 419.38f, 831.37f)
                quadTo(410.75f, 840f, 398f, 840f)
                lineTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.37f)
                quadTo(120f, 822.75f, 120f, 810f)
                close()
                moveTo(533f, 810f)
                lineTo(533f, 645f)
                quadTo(533f, 632.25f, 541.63f, 623.62f)
                quadTo(550.25f, 615f, 563f, 615f)
                lineTo(810f, 615f)
                quadTo(822.75f, 615f, 831.38f, 623.62f)
                quadTo(840f, 632.25f, 840f, 645f)
                lineTo(840f, 810f)
                quadTo(840f, 822.75f, 831.38f, 831.37f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(563f, 840f)
                quadTo(550.25f, 840f, 541.63f, 831.37f)
                quadTo(533f, 822.75f, 533f, 810f)
                close()
                moveTo(120f, 480f)
                lineTo(120f, 150f)
                quadTo(120f, 137.25f, 128.63f, 128.62f)
                quadTo(137.25f, 120f, 150f, 120f)
                lineTo(810f, 120f)
                quadTo(822.75f, 120f, 831.38f, 128.62f)
                quadTo(840f, 137.25f, 840f, 150f)
                lineTo(840f, 480f)
                quadTo(840f, 492.75f, 831.38f, 501.37f)
                quadTo(822.75f, 510f, 810f, 510f)
                lineTo(150f, 510f)
                quadTo(137.25f, 510f, 128.63f, 501.37f)
                quadTo(120f, 492.75f, 120f, 480f)
                close()
                moveTo(180f, 780f)
                lineTo(368f, 780f)
                lineTo(368f, 675f)
                lineTo(180f, 675f)
                lineTo(180f, 780f)
                close()
                moveTo(593f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 675f)
                lineTo(593f, 675f)
                lineTo(593f, 780f)
                close()
                moveTo(274f, 727f)
                close()
                moveTo(687f, 727f)
                close()
            }
        }.build()
        return _TileLarge!!
    }

@Suppress("ObjectPropertyName")
private var _TileLarge: ImageVector? = null
