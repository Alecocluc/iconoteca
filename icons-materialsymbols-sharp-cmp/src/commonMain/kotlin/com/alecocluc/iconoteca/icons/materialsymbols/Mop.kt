package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Mop: ImageVector
    get() {
        if (_Mop != null) {
            return _Mop!!
        }
        _Mop = ImageVector.Builder(
            name = "Mop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(420f, 440f)
                lineTo(540f, 440f)
                lineTo(540f, 160f)
                quadTo(540f, 135f, 522.5f, 117.5f)
                quadTo(505f, 100f, 480f, 100f)
                quadTo(455f, 100f, 437.5f, 117.25f)
                quadTo(420f, 134.5f, 420f, 160f)
                lineTo(420f, 440f)
                close()
                moveTo(180f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 500f)
                lineTo(180f, 500f)
                lineTo(180f, 620f)
                close()
                moveTo(116f, 860f)
                lineTo(250f, 860f)
                lineTo(250f, 740f)
                lineTo(310f, 740f)
                lineTo(310f, 860f)
                lineTo(450f, 860f)
                lineTo(450f, 740f)
                lineTo(510f, 740f)
                lineTo(510f, 860f)
                lineTo(650f, 860f)
                lineTo(650f, 740f)
                lineTo(710f, 740f)
                lineTo(710f, 860f)
                lineTo(844f, 860f)
                lineTo(794f, 660f)
                lineTo(166f, 660f)
                lineTo(116f, 860f)
                close()
                moveTo(40f, 920f)
                lineTo(120f, 600f)
                lineTo(120f, 440f)
                lineTo(360f, 440f)
                lineTo(360f, 160f)
                quadTo(360f, 110f, 395f, 75f)
                quadTo(430f, 40f, 480f, 40f)
                quadTo(530f, 40f, 565f, 75f)
                quadTo(600f, 110f, 600f, 160f)
                lineTo(600f, 440f)
                lineTo(840f, 440f)
                lineTo(840f, 600f)
                lineTo(920f, 920f)
                lineTo(40f, 920f)
                close()
                moveTo(780f, 500f)
                lineTo(180f, 500f)
                lineTo(780f, 500f)
                close()
                moveTo(540f, 440f)
                lineTo(420f, 440f)
                lineTo(540f, 440f)
                close()
            }
        }.build()
        return _Mop!!
    }

@Suppress("ObjectPropertyName")
private var _Mop: ImageVector? = null
