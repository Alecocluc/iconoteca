package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatItalic: ImageVector
    get() {
        if (_FormatItalic != null) {
            return _FormatItalic!!
        }
        _FormatItalic = ImageVector.Builder(
            name = "FormatItalic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 761f)
                lineTo(224f, 681f)
                lineTo(358f, 681f)
                lineTo(497f, 272f)
                lineTo(338f, 272f)
                lineTo(338f, 192f)
                lineTo(718f, 192f)
                lineTo(718f, 272f)
                lineTo(584f, 272f)
                lineTo(445f, 681f)
                lineTo(604f, 681f)
                lineTo(604f, 761f)
                lineTo(224f, 761f)
                close()
            }
        }.build()
        return _FormatItalic!!
    }

@Suppress("ObjectPropertyName")
private var _FormatItalic: ImageVector? = null
