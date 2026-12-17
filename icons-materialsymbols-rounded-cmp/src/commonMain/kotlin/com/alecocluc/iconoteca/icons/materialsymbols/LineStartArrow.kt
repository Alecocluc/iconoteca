package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LineStartArrow: ImageVector
    get() {
        if (_LineStartArrow != null) {
            return _LineStartArrow!!
        }
        _LineStartArrow = ImageVector.Builder(
            name = "LineStartArrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(474f, 731f)
                lineTo(120f, 505f)
                quadTo(106f, 496f, 106f, 480f)
                quadTo(106f, 464f, 120f, 455f)
                lineTo(474f, 229f)
                quadTo(489f, 219f, 504.5f, 228f)
                quadTo(520f, 237f, 520f, 255f)
                lineTo(520f, 450f)
                lineTo(850f, 450f)
                quadTo(863f, 450f, 871.5f, 458.5f)
                quadTo(880f, 467f, 880f, 480f)
                quadTo(880f, 493f, 871.5f, 501.5f)
                quadTo(863f, 510f, 850f, 510f)
                lineTo(520f, 510f)
                lineTo(520f, 705f)
                quadTo(520f, 723f, 504.5f, 732f)
                quadTo(489f, 741f, 474f, 731f)
                close()
                moveTo(460f, 651f)
                lineTo(460f, 309f)
                lineTo(192f, 480f)
                lineTo(460f, 651f)
                close()
                moveTo(460f, 480f)
                close()
            }
        }.build()
        return _LineStartArrow!!
    }

@Suppress("ObjectPropertyName")
private var _LineStartArrow: ImageVector? = null
