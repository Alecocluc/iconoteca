package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FitWidth: ImageVector
    get() {
        if (_FitWidth != null) {
            return _FitWidth!!
        }
        _FitWidth = ImageVector.Builder(
            name = "FitWidth",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 810f)
                lineTo(120f, 150f)
                quadTo(120f, 137.25f, 128.68f, 128.62f)
                quadTo(137.35f, 120f, 150.18f, 120f)
                quadTo(163f, 120f, 171.5f, 128.62f)
                quadTo(180f, 137.25f, 180f, 150f)
                lineTo(180f, 810f)
                quadTo(180f, 822.75f, 171.32f, 831.37f)
                quadTo(162.65f, 840f, 149.82f, 840f)
                quadTo(137f, 840f, 128.5f, 831.37f)
                quadTo(120f, 822.75f, 120f, 810f)
                close()
                moveTo(780f, 810f)
                lineTo(780f, 150f)
                quadTo(780f, 137.25f, 788.68f, 128.62f)
                quadTo(797.35f, 120f, 810.18f, 120f)
                quadTo(823f, 120f, 831.5f, 128.62f)
                quadTo(840f, 137.25f, 840f, 150f)
                lineTo(840f, 810f)
                quadTo(840f, 822.75f, 831.32f, 831.37f)
                quadTo(822.65f, 840f, 809.82f, 840f)
                quadTo(797f, 840f, 788.5f, 831.37f)
                quadTo(780f, 822.75f, 780f, 810f)
                close()
                moveTo(458.5f, 501.32f)
                quadTo(450f, 492.65f, 450f, 479.82f)
                quadTo(450f, 467f, 458.68f, 458.5f)
                quadTo(467.35f, 450f, 480.18f, 450f)
                quadTo(493f, 450f, 501.5f, 458.68f)
                quadTo(510f, 467.35f, 510f, 480.18f)
                quadTo(510f, 493f, 501.32f, 501.5f)
                quadTo(492.65f, 510f, 479.82f, 510f)
                quadTo(467f, 510f, 458.5f, 501.32f)
                close()
                moveTo(293.5f, 501.32f)
                quadTo(285f, 492.65f, 285f, 479.82f)
                quadTo(285f, 467f, 293.68f, 458.5f)
                quadTo(302.35f, 450f, 315.18f, 450f)
                quadTo(328f, 450f, 336.5f, 458.68f)
                quadTo(345f, 467.35f, 345f, 480.18f)
                quadTo(345f, 493f, 336.32f, 501.5f)
                quadTo(327.65f, 510f, 314.82f, 510f)
                quadTo(302f, 510f, 293.5f, 501.32f)
                close()
                moveTo(623.5f, 501.32f)
                quadTo(615f, 492.65f, 615f, 479.82f)
                quadTo(615f, 467f, 623.68f, 458.5f)
                quadTo(632.35f, 450f, 645.18f, 450f)
                quadTo(658f, 450f, 666.5f, 458.68f)
                quadTo(675f, 467.35f, 675f, 480.18f)
                quadTo(675f, 493f, 666.32f, 501.5f)
                quadTo(657.65f, 510f, 644.82f, 510f)
                quadTo(632f, 510f, 623.5f, 501.32f)
                close()
            }
        }.build()
        return _FitWidth!!
    }

@Suppress("ObjectPropertyName")
private var _FitWidth: ImageVector? = null
