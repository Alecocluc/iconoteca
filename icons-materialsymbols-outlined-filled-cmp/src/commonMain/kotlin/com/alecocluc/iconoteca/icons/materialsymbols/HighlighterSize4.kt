package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HighlighterSize4: ImageVector
    get() {
        if (_HighlighterSize4 != null) {
            return _HighlighterSize4!!
        }
        _HighlighterSize4 = ImageVector.Builder(
            name = "HighlighterSize4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(353f, 833f)
                lineTo(127f, 607f)
                quadTo(118f, 598f, 118f, 585.5f)
                quadTo(118f, 573f, 127f, 564f)
                lineTo(564f, 127f)
                quadTo(573f, 118f, 585f, 118f)
                quadTo(597f, 118f, 606f, 127f)
                lineTo(833f, 353f)
                quadTo(842f, 362f, 842f, 374.5f)
                quadTo(842f, 387f, 833f, 396f)
                lineTo(396f, 833f)
                quadTo(387f, 842f, 374.5f, 842f)
                quadTo(362f, 842f, 353f, 833f)
                close()
            }
        }.build()
        return _HighlighterSize4!!
    }

@Suppress("ObjectPropertyName")
private var _HighlighterSize4: ImageVector? = null
