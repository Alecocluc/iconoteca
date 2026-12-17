package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Taunt: ImageVector
    get() {
        if (_Taunt != null) {
            return _Taunt!!
        }
        _Taunt = ImageVector.Builder(
            name = "Taunt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 542f)
                quadTo(183f, 553f, 160f, 547.5f)
                quadTo(137f, 542f, 126f, 521f)
                quadTo(113f, 496f, 121.5f, 469f)
                quadTo(130f, 442f, 157f, 433f)
                lineTo(495f, 319f)
                lineTo(523f, 374f)
                lineTo(204f, 542f)
                close()
                moveTo(250f, 840f)
                lineTo(250f, 586f)
                lineTo(603f, 400f)
                lineTo(585f, 365f)
                lineTo(805f, 256f)
                lineTo(832f, 311f)
                lineTo(550f, 522f)
                lineTo(550f, 840f)
                lineTo(250f, 840f)
                close()
                moveTo(208f, 342f)
                quadTo(170f, 304f, 170f, 250f)
                quadTo(170f, 196f, 208f, 158f)
                quadTo(246f, 120f, 300f, 120f)
                quadTo(354f, 120f, 392f, 158f)
                quadTo(430f, 196f, 430f, 250f)
                quadTo(430f, 304f, 392f, 342f)
                quadTo(354f, 380f, 300f, 380f)
                quadTo(246f, 380f, 208f, 342f)
                close()
            }
        }.build()
        return _Taunt!!
    }

@Suppress("ObjectPropertyName")
private var _Taunt: ImageVector? = null
