package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BarChart4Bars: ImageVector
    get() {
        if (_BarChart4Bars != null) {
            return _BarChart4Bars!!
        }
        _BarChart4Bars = ImageVector.Builder(
            name = "BarChart4Bars",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 830f)
                lineTo(80f, 770f)
                lineTo(880f, 770f)
                lineTo(880f, 830f)
                lineTo(80f, 830f)
                close()
                moveTo(120f, 710f)
                lineTo(120f, 440f)
                lineTo(220f, 440f)
                lineTo(220f, 710f)
                lineTo(120f, 710f)
                close()
                moveTo(326f, 710f)
                lineTo(326f, 240f)
                lineTo(426f, 240f)
                lineTo(426f, 710f)
                lineTo(326f, 710f)
                close()
                moveTo(533f, 710f)
                lineTo(533f, 360f)
                lineTo(633f, 360f)
                lineTo(633f, 710f)
                lineTo(533f, 710f)
                close()
                moveTo(740f, 710f)
                lineTo(740f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 710f)
                lineTo(740f, 710f)
                close()
            }
        }.build()
        return _BarChart4Bars!!
    }

@Suppress("ObjectPropertyName")
private var _BarChart4Bars: ImageVector? = null
