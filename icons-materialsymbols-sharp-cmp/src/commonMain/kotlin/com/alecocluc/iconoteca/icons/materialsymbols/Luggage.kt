package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Luggage: ImageVector
    get() {
        if (_Luggage != null) {
            return _Luggage!!
        }
        _Luggage = ImageVector.Builder(
            name = "Luggage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 840f)
                lineTo(200f, 840f)
                lineTo(200f, 240f)
                lineTo(365f, 240f)
                lineTo(365f, 80f)
                lineTo(595f, 80f)
                lineTo(595f, 240f)
                lineTo(760f, 240f)
                lineTo(760f, 840f)
                lineTo(700f, 840f)
                quadTo(700f, 857f, 688.5f, 868.5f)
                quadTo(677f, 880f, 660f, 880f)
                quadTo(643f, 880f, 631.5f, 868.5f)
                quadTo(620f, 857f, 620f, 840f)
                lineTo(340f, 840f)
                quadTo(340f, 857f, 328.5f, 868.5f)
                quadTo(317f, 880f, 300f, 880f)
                quadTo(283f, 880f, 271.5f, 868.5f)
                quadTo(260f, 857f, 260f, 840f)
                close()
                moveTo(260f, 780f)
                lineTo(700f, 780f)
                lineTo(700f, 300f)
                lineTo(260f, 300f)
                lineTo(260f, 780f)
                close()
                moveTo(365f, 720f)
                lineTo(425f, 720f)
                lineTo(425f, 360f)
                lineTo(365f, 360f)
                lineTo(365f, 720f)
                close()
                moveTo(535f, 720f)
                lineTo(595f, 720f)
                lineTo(595f, 360f)
                lineTo(535f, 360f)
                lineTo(535f, 720f)
                close()
                moveTo(425f, 240f)
                lineTo(535f, 240f)
                lineTo(535f, 140f)
                lineTo(425f, 140f)
                lineTo(425f, 240f)
                close()
                moveTo(480f, 540f)
                close()
            }
        }.build()
        return _Luggage!!
    }

@Suppress("ObjectPropertyName")
private var _Luggage: ImageVector? = null
