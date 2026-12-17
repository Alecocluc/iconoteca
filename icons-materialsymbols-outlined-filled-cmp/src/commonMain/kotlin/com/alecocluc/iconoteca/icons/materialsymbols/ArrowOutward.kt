package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowOutward: ImageVector
    get() {
        if (_ArrowOutward != null) {
            return _ArrowOutward!!
        }
        _ArrowOutward = ImageVector.Builder(
            name = "ArrowOutward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242f, 714f)
                lineTo(200f, 672f)
                lineTo(612f, 260f)
                lineTo(234f, 260f)
                lineTo(234f, 200f)
                lineTo(714f, 200f)
                lineTo(714f, 680f)
                lineTo(654f, 680f)
                lineTo(654f, 302f)
                lineTo(242f, 714f)
                close()
            }
        }.build()
        return _ArrowOutward!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutward: ImageVector? = null
