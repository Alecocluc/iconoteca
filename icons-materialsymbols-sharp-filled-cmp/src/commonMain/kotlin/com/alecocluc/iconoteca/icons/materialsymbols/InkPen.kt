package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.InkPen: ImageVector
    get() {
        if (_InkPen != null) {
            return _InkPen!!
        }
        _InkPen = ImageVector.Builder(
            name = "InkPen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(585f, 499f)
                lineTo(461f, 375f)
                lineTo(616f, 220f)
                lineTo(586f, 190f)
                lineTo(352f, 424f)
                lineTo(309f, 381f)
                lineTo(587f, 103f)
                lineTo(660f, 176f)
                lineTo(730f, 106f)
                lineTo(854f, 230f)
                lineTo(585f, 499f)
                close()
                moveTo(244f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 716f)
                lineTo(418f, 418f)
                lineTo(542f, 542f)
                lineTo(244f, 840f)
                close()
            }
        }.build()
        return _InkPen!!
    }

@Suppress("ObjectPropertyName")
private var _InkPen: ImageVector? = null
