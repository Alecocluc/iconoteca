package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StackedLineChart: ImageVector
    get() {
        if (_StackedLineChart != null) {
            return _StackedLineChart!!
        }
        _StackedLineChart = ImageVector.Builder(
            name = "StackedLineChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 875f)
                lineTo(94f, 829f)
                lineTo(394f, 529f)
                lineTo(554f, 690f)
                lineTo(852f, 355f)
                lineTo(894f, 396f)
                lineTo(554f, 780f)
                lineTo(394f, 621f)
                lineTo(140f, 875f)
                close()
                moveTo(140f, 606f)
                lineTo(94f, 560f)
                lineTo(394f, 260f)
                lineTo(554f, 421f)
                lineTo(852f, 86f)
                lineTo(894f, 127f)
                lineTo(554f, 511f)
                lineTo(394f, 352f)
                lineTo(140f, 606f)
                close()
            }
        }.build()
        return _StackedLineChart!!
    }

@Suppress("ObjectPropertyName")
private var _StackedLineChart: ImageVector? = null
