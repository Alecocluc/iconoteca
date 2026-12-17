package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.StylusHighlighter: ImageVector
    get() {
        if (_StylusHighlighter != null) {
            return _StylusHighlighter!!
        }
        _StylusHighlighter = ImageVector.Builder(
            name = "StylusHighlighter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(281f, 634f)
                lineTo(281f, 120f)
                lineTo(355f, 120f)
                lineTo(678f, 276f)
                lineTo(678f, 634f)
                lineTo(281f, 634f)
                close()
                moveTo(341f, 574f)
                lineTo(618f, 574f)
                lineTo(618f, 315f)
                lineTo(341f, 181f)
                lineTo(341f, 574f)
                close()
                moveTo(160f, 840f)
                lineTo(199f, 734f)
                lineTo(761f, 734f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(341f, 574f)
                lineTo(618f, 574f)
                lineTo(341f, 574f)
                close()
            }
        }.build()
        return _StylusHighlighter!!
    }

@Suppress("ObjectPropertyName")
private var _StylusHighlighter: ImageVector? = null
