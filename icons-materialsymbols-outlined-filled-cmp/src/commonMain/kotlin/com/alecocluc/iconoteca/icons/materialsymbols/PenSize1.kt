package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PenSize1: ImageVector
    get() {
        if (_PenSize1 != null) {
            return _PenSize1!!
        }
        _PenSize1 = ImageVector.Builder(
            name = "PenSize1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(199f, 761f)
                quadTo(193f, 755f, 193f, 747f)
                quadTo(193f, 739f, 199f, 733f)
                lineTo(733f, 199f)
                quadTo(739f, 193f, 747f, 193f)
                quadTo(755f, 193f, 761f, 199f)
                quadTo(767f, 205f, 767f, 213f)
                quadTo(767f, 221f, 761f, 227f)
                lineTo(227f, 761f)
                quadTo(221f, 767f, 213f, 767f)
                quadTo(205f, 767f, 199f, 761f)
                close()
            }
        }.build()
        return _PenSize1!!
    }

@Suppress("ObjectPropertyName")
private var _PenSize1: ImageVector? = null
