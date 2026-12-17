package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatInkHighlighter: ImageVector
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
                moveTo(423f, 329f)
                lineTo(623f, 529f)
                lineTo(451f, 701f)
                quadTo(432f, 720f, 398.5f, 720f)
                quadTo(365f, 720f, 346f, 701f)
                lineTo(335f, 690f)
                lineTo(292f, 733f)
                lineTo(137f, 733f)
                lineTo(257f, 613f)
                lineTo(253f, 609f)
                quadTo(231f, 587f, 231.5f, 553.5f)
                quadTo(232f, 520f, 254f, 498f)
                lineTo(423f, 329f)
                close()
                moveTo(466f, 286f)
                lineTo(655f, 97f)
                quadTo(672f, 80f, 698f, 80f)
                quadTo(724f, 80f, 741f, 97f)
                lineTo(853f, 209f)
                quadTo(870f, 226f, 869.5f, 254.5f)
                quadTo(869f, 283f, 852f, 300f)
                lineTo(666f, 486f)
                lineTo(466f, 286f)
                close()
            }
        }.build()
        return _FormatInkHighlighter!!
    }

@Suppress("ObjectPropertyName")
private var _FormatInkHighlighter: ImageVector? = null
