package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Metro: ImageVector
    get() {
        if (_Metro != null) {
            return _Metro!!
        }
        _Metro = ImageVector.Builder(
            name = "Metro",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 790f)
                lineTo(120f, 189f)
                quadTo(120f, 159.95f, 140f, 139.97f)
                quadTo(160f, 120f, 189.09f, 120f)
                lineTo(220f, 120f)
                quadTo(241.33f, 120f, 258.67f, 132f)
                quadTo(276f, 144f, 284f, 164f)
                lineTo(480f, 677f)
                lineTo(674f, 168f)
                quadTo(682.12f, 146.26f, 701.06f, 133.13f)
                quadTo(720f, 120f, 743.45f, 120f)
                lineTo(766f, 120f)
                quadTo(796.68f, 120f, 818.34f, 141.66f)
                quadTo(840f, 163.32f, 840f, 194f)
                lineTo(840f, 790f)
                quadTo(840f, 810.83f, 825.38f, 825.42f)
                quadTo(810.76f, 840f, 789.88f, 840f)
                quadTo(769f, 840f, 754.5f, 825.42f)
                quadTo(740f, 810.83f, 740f, 790f)
                lineTo(740f, 281f)
                lineTo(535f, 812f)
                quadTo(530f, 824f, 519.54f, 831.5f)
                quadTo(509.08f, 839f, 496f, 839f)
                lineTo(463.74f, 839f)
                quadTo(451f, 839f, 440.5f, 831.5f)
                quadTo(430f, 824f, 425f, 812f)
                lineTo(220f, 285f)
                lineTo(220f, 790f)
                quadTo(220f, 810.83f, 205.38f, 825.42f)
                quadTo(190.76f, 840f, 169.88f, 840f)
                quadTo(149f, 840f, 134.5f, 825.42f)
                quadTo(120f, 810.83f, 120f, 790f)
                close()
            }
        }.build()
        return _Metro!!
    }

@Suppress("ObjectPropertyName")
private var _Metro: ImageVector? = null
