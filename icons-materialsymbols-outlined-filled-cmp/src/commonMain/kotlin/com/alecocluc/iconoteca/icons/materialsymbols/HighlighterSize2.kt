package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HighlighterSize2: ImageVector
    get() {
        if (_HighlighterSize2 != null) {
            return _HighlighterSize2!!
        }
        _HighlighterSize2 = ImageVector.Builder(
            name = "HighlighterSize2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(282f, 762f)
                lineTo(198f, 678f)
                quadTo(189f, 669f, 189f, 656.5f)
                quadTo(189f, 644f, 198f, 635f)
                lineTo(635f, 198f)
                quadTo(644f, 189f, 656.5f, 189f)
                quadTo(669f, 189f, 678f, 198f)
                lineTo(762f, 283f)
                quadTo(770f, 292f, 770.5f, 304f)
                quadTo(771f, 316f, 762f, 325f)
                lineTo(325f, 762f)
                quadTo(316f, 771f, 303.5f, 771f)
                quadTo(291f, 771f, 282f, 762f)
                close()
            }
        }.build()
        return _HighlighterSize2!!
    }

@Suppress("ObjectPropertyName")
private var _HighlighterSize2: ImageVector? = null
