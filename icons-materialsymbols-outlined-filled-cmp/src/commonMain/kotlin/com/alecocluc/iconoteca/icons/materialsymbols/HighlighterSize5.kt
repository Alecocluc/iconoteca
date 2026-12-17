package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HighlighterSize5: ImageVector
    get() {
        if (_HighlighterSize5 != null) {
            return _HighlighterSize5!!
        }
        _HighlighterSize5 = ImageVector.Builder(
            name = "HighlighterSize5",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(410f, 890f)
                lineTo(70f, 550f)
                quadTo(61f, 541f, 61f, 529f)
                quadTo(61f, 517f, 70f, 508f)
                lineTo(508f, 70f)
                quadTo(516f, 62f, 528.5f, 62f)
                quadTo(541f, 62f, 550f, 71f)
                lineTo(890f, 410f)
                quadTo(899f, 419f, 899f, 431f)
                quadTo(899f, 443f, 890f, 452f)
                lineTo(452f, 890f)
                quadTo(443f, 899f, 431f, 899f)
                quadTo(419f, 899f, 410f, 890f)
                close()
            }
        }.build()
        return _HighlighterSize5!!
    }

@Suppress("ObjectPropertyName")
private var _HighlighterSize5: ImageVector? = null
