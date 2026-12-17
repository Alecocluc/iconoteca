package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Curtains: ImageVector
    get() {
        if (_Curtains != null) {
            return _Curtains!!
        }
        _Curtains = ImageVector.Builder(
            name = "Curtains",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 780f)
                lineTo(160f, 180f)
                quadTo(160f, 155f, 177.5f, 137.5f)
                quadTo(195f, 120f, 220f, 120f)
                lineTo(740f, 120f)
                quadTo(765f, 120f, 782.5f, 137.5f)
                quadTo(800f, 155f, 800f, 180f)
                lineTo(800f, 780f)
                lineTo(850f, 780f)
                quadTo(863f, 780f, 871.5f, 788.5f)
                quadTo(880f, 797f, 880f, 810f)
                quadTo(880f, 823f, 871.5f, 831.5f)
                quadTo(863f, 840f, 850f, 840f)
                lineTo(110f, 840f)
                quadTo(97f, 840f, 88.5f, 831.5f)
                quadTo(80f, 823f, 80f, 810f)
                quadTo(80f, 797f, 88.5f, 788.5f)
                quadTo(97f, 780f, 110f, 780f)
                lineTo(160f, 780f)
                close()
                moveTo(242f, 480f)
                quadTo(336f, 509f, 388.5f, 597.5f)
                quadTo(441f, 686f, 449f, 780f)
                lineTo(511f, 780f)
                quadTo(519f, 686f, 571f, 597.5f)
                quadTo(623f, 509f, 717f, 480f)
                quadTo(623f, 451f, 571f, 362.5f)
                quadTo(519f, 274f, 511f, 180f)
                lineTo(448f, 180f)
                quadTo(440f, 274f, 388f, 362.5f)
                quadTo(336f, 451f, 242f, 480f)
                close()
            }
        }.build()
        return _Curtains!!
    }

@Suppress("ObjectPropertyName")
private var _Curtains: ImageVector? = null
