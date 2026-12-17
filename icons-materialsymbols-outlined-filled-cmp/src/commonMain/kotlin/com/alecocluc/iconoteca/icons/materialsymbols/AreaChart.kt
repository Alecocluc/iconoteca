package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AreaChart: ImageVector
    get() {
        if (_AreaChart != null) {
            return _AreaChart!!
        }
        _AreaChart = ImageVector.Builder(
            name = "AreaChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 690f)
                lineTo(472f, 402f)
                lineTo(312f, 623f)
                lineTo(120f, 469f)
                lineTo(120f, 280f)
                lineTo(280f, 400f)
                lineTo(480f, 120f)
                lineTo(680f, 280f)
                lineTo(840f, 280f)
                lineTo(840f, 690f)
                close()
                moveTo(120f, 800f)
                lineTo(120f, 546f)
                lineTo(324f, 709f)
                lineTo(484f, 488f)
                lineTo(840f, 766f)
                lineTo(840f, 800f)
                lineTo(120f, 800f)
                close()
            }
        }.build()
        return _AreaChart!!
    }

@Suppress("ObjectPropertyName")
private var _AreaChart: ImageVector? = null
