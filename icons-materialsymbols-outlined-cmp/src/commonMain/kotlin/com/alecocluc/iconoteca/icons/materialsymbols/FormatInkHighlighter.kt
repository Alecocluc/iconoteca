package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FormatInkHighlighter: ImageVector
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
                lineTo(466f, 371f)
                lineTo(284f, 553f)
                lineTo(399f, 668f)
                lineTo(581f, 486f)
                close()
                moveTo(509f, 328f)
                lineTo(624f, 443f)
                lineTo(810f, 257f)
                lineTo(695f, 142f)
                lineTo(509f, 328f)
                close()
                moveTo(445f, 307f)
                lineTo(645f, 507f)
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
                lineTo(445f, 307f)
                close()
                moveTo(445f, 307f)
                lineTo(655f, 97f)
                quadTo(672f, 80f, 698f, 80f)
                quadTo(724f, 80f, 741f, 97f)
                lineTo(853f, 209f)
                quadTo(870f, 226f, 869.5f, 254.5f)
                quadTo(869f, 283f, 852f, 300f)
                lineTo(645f, 507f)
                lineTo(445f, 307f)
                close()
            }
        }.build()
        return _FormatInkHighlighter!!
    }

@Suppress("ObjectPropertyName")
private var _FormatInkHighlighter: ImageVector? = null
