package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowUpwardAlt: ImageVector
    get() {
        if (_ArrowUpwardAlt != null) {
            return _ArrowUpwardAlt!!
        }
        _ArrowUpwardAlt = ImageVector.Builder(
            name = "ArrowUpwardAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(452f, 716f)
                lineTo(452f, 316f)
                lineTo(282f, 483f)
                lineTo(240f, 440f)
                lineTo(481f, 199f)
                lineTo(722f, 440f)
                lineTo(680f, 482f)
                lineTo(512f, 314f)
                lineTo(512f, 716f)
                lineTo(452f, 716f)
                close()
            }
        }.build()
        return _ArrowUpwardAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpwardAlt: ImageVector? = null
