package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowOutward: ImageVector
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
                moveTo(654f, 302f)
                lineTo(263f, 693f)
                quadTo(254f, 702f, 242f, 702f)
                quadTo(230f, 702f, 221f, 693f)
                quadTo(212f, 684f, 212f, 672f)
                quadTo(212f, 660f, 221f, 651f)
                lineTo(612f, 260f)
                lineTo(264f, 260f)
                quadTo(251.25f, 260f, 242.63f, 251.32f)
                quadTo(234f, 242.65f, 234f, 229.82f)
                quadTo(234f, 217f, 242.63f, 208.5f)
                quadTo(251.25f, 200f, 264f, 200f)
                lineTo(684f, 200f)
                quadTo(696.75f, 200f, 705.38f, 208.62f)
                quadTo(714f, 217.25f, 714f, 230f)
                lineTo(714f, 650f)
                quadTo(714f, 662.75f, 705.32f, 671.37f)
                quadTo(696.65f, 680f, 683.82f, 680f)
                quadTo(671f, 680f, 662.5f, 671.37f)
                quadTo(654f, 662.75f, 654f, 650f)
                lineTo(654f, 302f)
                close()
            }
        }.build()
        return _ArrowOutward!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutward: ImageVector? = null
