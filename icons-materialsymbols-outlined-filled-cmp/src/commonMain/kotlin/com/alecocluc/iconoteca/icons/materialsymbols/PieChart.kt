package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PieChart: ImageVector
    get() {
        if (_PieChart != null) {
            return _PieChart!!
        }
        _PieChart = ImageVector.Builder(
            name = "PieChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 450f)
                lineTo(510f, 141f)
                quadTo(633f, 149f, 720.5f, 238.5f)
                quadTo(808f, 328f, 819f, 450f)
                lineTo(510f, 450f)
                close()
                moveTo(450f, 819f)
                quadTo(319f, 808f, 229.5f, 710f)
                quadTo(140f, 612f, 140f, 480f)
                quadTo(140f, 348f, 229.5f, 250f)
                quadTo(319f, 152f, 450f, 141f)
                lineTo(450f, 819f)
                close()
                moveTo(510f, 819f)
                lineTo(510f, 510f)
                lineTo(819f, 510f)
                quadTo(808f, 632f, 720.5f, 721.5f)
                quadTo(633f, 811f, 510f, 819f)
                close()
            }
        }.build()
        return _PieChart!!
    }

@Suppress("ObjectPropertyName")
private var _PieChart: ImageVector? = null
