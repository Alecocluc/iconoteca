package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DragPan: ImageVector
    get() {
        if (_DragPan != null) {
            return _DragPan!!
        }
        _DragPan = ImageVector.Builder(
            name = "DragPan",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                lineTo(317f, 717f)
                lineTo(361f, 673f)
                lineTo(450f, 762f)
                lineTo(450f, 510f)
                lineTo(198f, 510f)
                lineTo(282f, 594f)
                lineTo(238f, 638f)
                lineTo(80f, 480f)
                lineTo(239f, 321f)
                lineTo(283f, 365f)
                lineTo(198f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 198f)
                lineTo(366f, 282f)
                lineTo(322f, 238f)
                lineTo(480f, 80f)
                lineTo(638f, 238f)
                lineTo(594f, 282f)
                lineTo(510f, 198f)
                lineTo(510f, 450f)
                lineTo(762f, 450f)
                lineTo(678f, 366f)
                lineTo(722f, 322f)
                lineTo(880f, 480f)
                lineTo(722f, 638f)
                lineTo(678f, 594f)
                lineTo(762f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 762f)
                lineTo(599f, 673f)
                lineTo(643f, 717f)
                lineTo(480f, 880f)
                close()
            }
        }.build()
        return _DragPan!!
    }

@Suppress("ObjectPropertyName")
private var _DragPan: ImageVector? = null
