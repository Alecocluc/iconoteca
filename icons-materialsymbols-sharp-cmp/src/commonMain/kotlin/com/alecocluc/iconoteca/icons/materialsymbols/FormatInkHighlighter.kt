package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FormatInkHighlighter: ImageVector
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
                moveTo(581f, 486f)
                lineTo(523f, 429f)
                lineTo(466f, 371f)
                lineTo(284f, 553f)
                lineTo(399f, 668f)
                lineTo(581f, 486f)
                close()
                moveTo(509f, 328f)
                lineTo(566f, 386f)
                lineTo(624f, 443f)
                lineTo(810f, 257f)
                lineTo(695f, 142f)
                lineTo(509f, 328f)
                close()
                moveTo(137f, 733f)
                lineTo(257f, 613f)
                lineTo(219f, 575f)
                lineTo(219f, 533f)
                lineTo(445f, 307f)
                lineTo(645f, 507f)
                lineTo(420f, 732f)
                lineTo(377f, 732f)
                lineTo(335f, 690f)
                lineTo(292f, 733f)
                lineTo(137f, 733f)
                close()
                moveTo(445f, 307f)
                lineTo(698f, 54f)
                lineTo(898f, 254f)
                lineTo(645f, 507f)
                lineTo(445f, 307f)
                close()
            }
        }.build()
        return _FormatInkHighlighter!!
    }

@Suppress("ObjectPropertyName")
private var _FormatInkHighlighter: ImageVector? = null
