package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatItalic: ImageVector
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
                moveTo(264f, 761f)
                quadTo(247.2f, 761f, 235.6f, 749.36f)
                quadTo(224f, 737.72f, 224f, 720.86f)
                quadTo(224f, 704f, 235.6f, 692.5f)
                quadTo(247.2f, 681f, 264f, 681f)
                lineTo(358f, 681f)
                lineTo(497f, 272f)
                lineTo(378f, 272f)
                quadTo(361.2f, 272f, 349.6f, 260.36f)
                quadTo(338f, 248.72f, 338f, 231.86f)
                quadTo(338f, 215f, 349.6f, 203.5f)
                quadTo(361.2f, 192f, 378f, 192f)
                lineTo(678f, 192f)
                quadTo(694.8f, 192f, 706.4f, 203.64f)
                quadTo(718f, 215.28f, 718f, 232.14f)
                quadTo(718f, 249f, 706.4f, 260.5f)
                quadTo(694.8f, 272f, 678f, 272f)
                lineTo(584f, 272f)
                lineTo(445f, 681f)
                lineTo(564f, 681f)
                quadTo(580.8f, 681f, 592.4f, 692.64f)
                quadTo(604f, 704.28f, 604f, 721.14f)
                quadTo(604f, 738f, 592.4f, 749.5f)
                quadTo(580.8f, 761f, 564f, 761f)
                lineTo(264f, 761f)
                close()
            }
        }.build()
        return _FormatItalic!!
    }

@Suppress("ObjectPropertyName")
private var _FormatItalic: ImageVector? = null
