package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SolarPower: ImageVector
    get() {
        if (_SolarPower != null) {
            return _SolarPower!!
        }
        _SolarPower = ImageVector.Builder(
            name = "SolarPower",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(160f, 480f)
                lineTo(800f, 480f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(120f, 140f)
                lineTo(120f, 80f)
                lineTo(240f, 80f)
                lineTo(240f, 140f)
                lineTo(120f, 140f)
                close()
                moveTo(154f, 820f)
                lineTo(450f, 820f)
                lineTo(450f, 710f)
                lineTo(176f, 710f)
                lineTo(154f, 820f)
                close()
                moveTo(234f, 360f)
                lineTo(191f, 318f)
                lineTo(276f, 233f)
                lineTo(319f, 275f)
                lineTo(234f, 360f)
                close()
                moveTo(188f, 650f)
                lineTo(450f, 650f)
                lineTo(450f, 540f)
                lineTo(210f, 540f)
                lineTo(188f, 650f)
                close()
                moveTo(355f, 207.5f)
                quadTo(304f, 155f, 300f, 80f)
                lineTo(360f, 80f)
                quadTo(363f, 130f, 397f, 165f)
                quadTo(431f, 200f, 480f, 200f)
                quadTo(529f, 200f, 563f, 165f)
                quadTo(597f, 130f, 600f, 80f)
                lineTo(660f, 80f)
                quadTo(656f, 155f, 605f, 207.5f)
                quadTo(554f, 260f, 480f, 260f)
                quadTo(406f, 260f, 355f, 207.5f)
                close()
                moveTo(480f, 80f)
                close()
                moveTo(450f, 440f)
                lineTo(450f, 320f)
                lineTo(510f, 320f)
                lineTo(510f, 440f)
                lineTo(450f, 440f)
                close()
                moveTo(510f, 820f)
                lineTo(806f, 820f)
                lineTo(784f, 710f)
                lineTo(510f, 710f)
                lineTo(510f, 820f)
                close()
                moveTo(510f, 650f)
                lineTo(772f, 650f)
                lineTo(750f, 540f)
                lineTo(510f, 540f)
                lineTo(510f, 650f)
                close()
                moveTo(726f, 359f)
                lineTo(641f, 274f)
                lineTo(683f, 232f)
                lineTo(769f, 316f)
                lineTo(726f, 359f)
                close()
                moveTo(720f, 140f)
                lineTo(720f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 140f)
                lineTo(720f, 140f)
                close()
            }
        }.build()
        return _SolarPower!!
    }

@Suppress("ObjectPropertyName")
private var _SolarPower: ImageVector? = null
