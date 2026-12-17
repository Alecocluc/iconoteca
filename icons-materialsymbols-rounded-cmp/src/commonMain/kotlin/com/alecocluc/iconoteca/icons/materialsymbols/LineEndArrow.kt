package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LineEndArrow: ImageVector
    get() {
        if (_LineEndArrow != null) {
            return _LineEndArrow!!
        }
        _LineEndArrow = ImageVector.Builder(
            name = "LineEndArrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(486f, 731f)
                quadTo(471f, 741f, 455.5f, 732f)
                quadTo(440f, 723f, 440f, 705f)
                lineTo(440f, 510f)
                lineTo(110f, 510f)
                quadTo(97f, 510f, 88.5f, 501.5f)
                quadTo(80f, 493f, 80f, 480f)
                quadTo(80f, 467f, 88.5f, 458.5f)
                quadTo(97f, 450f, 110f, 450f)
                lineTo(440f, 450f)
                lineTo(440f, 255f)
                quadTo(440f, 237f, 455.5f, 228f)
                quadTo(471f, 219f, 486f, 229f)
                lineTo(840f, 455f)
                quadTo(854f, 464f, 854f, 480f)
                quadTo(854f, 496f, 840f, 505f)
                lineTo(486f, 731f)
                close()
                moveTo(500f, 651f)
                lineTo(768f, 480f)
                lineTo(500f, 309f)
                lineTo(500f, 651f)
                close()
                moveTo(500f, 480f)
                close()
            }
        }.build()
        return _LineEndArrow!!
    }

@Suppress("ObjectPropertyName")
private var _LineEndArrow: ImageVector? = null
