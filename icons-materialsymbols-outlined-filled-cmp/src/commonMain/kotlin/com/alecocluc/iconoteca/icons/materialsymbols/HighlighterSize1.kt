package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HighlighterSize1: ImageVector
    get() {
        if (_HighlighterSize1 != null) {
            return _HighlighterSize1!!
        }
        _HighlighterSize1 = ImageVector.Builder(
            name = "HighlighterSize1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(268f, 748f)
                lineTo(212f, 692f)
                quadTo(203f, 683f, 203f, 670.5f)
                quadTo(203f, 658f, 212f, 649f)
                lineTo(649f, 212f)
                quadTo(658f, 203f, 670.5f, 203f)
                quadTo(683f, 203f, 692f, 212f)
                lineTo(748f, 268f)
                quadTo(757f, 277f, 757f, 289.5f)
                quadTo(757f, 302f, 748f, 311f)
                lineTo(310f, 748f)
                quadTo(301f, 757f, 289f, 757f)
                quadTo(277f, 757f, 268f, 748f)
                close()
            }
        }.build()
        return _HighlighterSize1!!
    }

@Suppress("ObjectPropertyName")
private var _HighlighterSize1: ImageVector? = null
