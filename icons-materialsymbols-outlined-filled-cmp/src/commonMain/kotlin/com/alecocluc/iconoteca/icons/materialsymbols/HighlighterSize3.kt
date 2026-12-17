package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HighlighterSize3: ImageVector
    get() {
        if (_HighlighterSize3 != null) {
            return _HighlighterSize3!!
        }
        _HighlighterSize3 = ImageVector.Builder(
            name = "HighlighterSize3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 790f)
                lineTo(169f, 649f)
                quadTo(160f, 640f, 160f, 628f)
                quadTo(160f, 616f, 169f, 607f)
                lineTo(606f, 169f)
                quadTo(615f, 160f, 627.5f, 160f)
                quadTo(640f, 160f, 649f, 169f)
                lineTo(790f, 311f)
                quadTo(799f, 320f, 799f, 332f)
                quadTo(799f, 344f, 790f, 353f)
                lineTo(353f, 790f)
                quadTo(344f, 799f, 331.5f, 799f)
                quadTo(319f, 799f, 310f, 790f)
                close()
            }
        }.build()
        return _HighlighterSize3!!
    }

@Suppress("ObjectPropertyName")
private var _HighlighterSize3: ImageVector? = null
