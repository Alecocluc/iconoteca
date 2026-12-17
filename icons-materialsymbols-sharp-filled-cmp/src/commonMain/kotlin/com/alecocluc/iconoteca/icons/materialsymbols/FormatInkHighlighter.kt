package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.FormatInkHighlighter: ImageVector
    get() {
        if (_FormatInkHighlighter != null) {
            return _FormatInkHighlighter!!
        }
        _FormatInkHighlighter = ImageVector.Builder(
            name = "FormatInkHighlighter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 960f)
                lineTo(80f, 839f)
                lineTo(880f, 839f)
                lineTo(880f, 960f)
                lineTo(80f, 960f)
                close()
                moveTo(137f, 733f)
                lineTo(257f, 613f)
                lineTo(219f, 575f)
                lineTo(219f, 533f)
                lineTo(423f, 329f)
                lineTo(623f, 529f)
                lineTo(420f, 732f)
                lineTo(377f, 732f)
                lineTo(335f, 690f)
                lineTo(292f, 733f)
                lineTo(137f, 733f)
                close()
                moveTo(466f, 286f)
                lineTo(698f, 54f)
                lineTo(898f, 254f)
                lineTo(666f, 486f)
                lineTo(466f, 286f)
                close()
            }
        }.build()
        return _FormatInkHighlighter!!
    }

@Suppress("ObjectPropertyName")
private var _FormatInkHighlighter: ImageVector? = null
