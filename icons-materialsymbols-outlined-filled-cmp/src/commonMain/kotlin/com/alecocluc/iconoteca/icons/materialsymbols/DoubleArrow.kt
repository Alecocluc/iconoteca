package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DoubleArrow: ImageVector
    get() {
        if (_DoubleArrow != null) {
            return _DoubleArrow!!
        }
        _DoubleArrow = ImageVector.Builder(
            name = "DoubleArrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242f, 760f)
                lineTo(452f, 480f)
                lineTo(242f, 200f)
                lineTo(316f, 200f)
                lineTo(526f, 480f)
                lineTo(316f, 760f)
                lineTo(242f, 760f)
                close()
                moveTo(494f, 760f)
                lineTo(704f, 480f)
                lineTo(494f, 200f)
                lineTo(568f, 200f)
                lineTo(778f, 480f)
                lineTo(568f, 760f)
                lineTo(494f, 760f)
                close()
            }
        }.build()
        return _DoubleArrow!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleArrow: ImageVector? = null
