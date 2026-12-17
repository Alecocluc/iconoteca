package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Pergola: ImageVector
    get() {
        if (_Pergola != null) {
            return _Pergola!!
        }
        _Pergola = ImageVector.Builder(
            name = "Pergola",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 810f)
                lineTo(120f, 110f)
                quadTo(120f, 97.25f, 128.68f, 88.62f)
                quadTo(137.35f, 80f, 150.18f, 80f)
                quadTo(163f, 80f, 171.5f, 88.62f)
                quadTo(180f, 97.25f, 180f, 110f)
                lineTo(180f, 160f)
                lineTo(780f, 160f)
                lineTo(780f, 110f)
                quadTo(780f, 97.25f, 788.68f, 88.62f)
                quadTo(797.35f, 80f, 810.18f, 80f)
                quadTo(823f, 80f, 831.5f, 88.62f)
                quadTo(840f, 97.25f, 840f, 110f)
                lineTo(840f, 810f)
                quadTo(840f, 822.75f, 831.32f, 831.37f)
                quadTo(822.65f, 840f, 809.82f, 840f)
                quadTo(797f, 840f, 788.5f, 831.37f)
                quadTo(780f, 822.75f, 780f, 810f)
                lineTo(780f, 380f)
                lineTo(180f, 380f)
                lineTo(180f, 810f)
                quadTo(180f, 822.75f, 171.32f, 831.37f)
                quadTo(162.65f, 840f, 149.82f, 840f)
                quadTo(137f, 840f, 128.5f, 831.37f)
                quadTo(120f, 822.75f, 120f, 810f)
                close()
                moveTo(180f, 320f)
                lineTo(780f, 320f)
                lineTo(780f, 220f)
                lineTo(180f, 220f)
                lineTo(180f, 320f)
                close()
                moveTo(450f, 810f)
                lineTo(450f, 710f)
                lineTo(360f, 710f)
                quadTo(347.25f, 710f, 338.63f, 701.32f)
                quadTo(330f, 692.65f, 330f, 679.82f)
                quadTo(330f, 667f, 338.63f, 658.5f)
                quadTo(347.25f, 650f, 360f, 650f)
                lineTo(600f, 650f)
                quadTo(612.75f, 650f, 621.38f, 658.68f)
                quadTo(630f, 667.35f, 630f, 680.18f)
                quadTo(630f, 693f, 621.38f, 701.5f)
                quadTo(612.75f, 710f, 600f, 710f)
                lineTo(510f, 710f)
                lineTo(510f, 810f)
                quadTo(510f, 822.75f, 501.32f, 831.37f)
                quadTo(492.65f, 840f, 479.82f, 840f)
                quadTo(467f, 840f, 458.5f, 831.37f)
                quadTo(450f, 822.75f, 450f, 810f)
                close()
                moveTo(180f, 320f)
                lineTo(180f, 220f)
                lineTo(180f, 320f)
                close()
            }
        }.build()
        return _Pergola!!
    }

@Suppress("ObjectPropertyName")
private var _Pergola: ImageVector? = null
