package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatOverline: ImageVector
    get() {
        if (_FormatOverline != null) {
            return _FormatOverline!!
        }
        _FormatOverline = ImageVector.Builder(
            name = "FormatOverline",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 180f)
                quadTo(217.25f, 180f, 208.63f, 171.32f)
                quadTo(200f, 162.65f, 200f, 149.82f)
                quadTo(200f, 137f, 208.63f, 128.5f)
                quadTo(217.25f, 120f, 230f, 120f)
                lineTo(730f, 120f)
                quadTo(742.75f, 120f, 751.38f, 128.68f)
                quadTo(760f, 137.35f, 760f, 150.18f)
                quadTo(760f, 163f, 751.38f, 171.5f)
                quadTo(742.75f, 180f, 730f, 180f)
                lineTo(230f, 180f)
                close()
                moveTo(281.5f, 758.5f)
                quadTo(200f, 677f, 200f, 560f)
                quadTo(200f, 443f, 281.5f, 361.5f)
                quadTo(363f, 280f, 480f, 280f)
                quadTo(597f, 280f, 678.5f, 361.5f)
                quadTo(760f, 443f, 760f, 560f)
                quadTo(760f, 677f, 678.5f, 758.5f)
                quadTo(597f, 840f, 480f, 840f)
                quadTo(363f, 840f, 281.5f, 758.5f)
                close()
                moveTo(621.5f, 701.74f)
                quadTo(680f, 643.47f, 680f, 560.24f)
                quadTo(680f, 477f, 621.74f, 418.5f)
                quadTo(563.47f, 360f, 480.24f, 360f)
                quadTo(397f, 360f, 338.5f, 418.26f)
                quadTo(280f, 476.53f, 280f, 559.76f)
                quadTo(280f, 643f, 338.26f, 701.5f)
                quadTo(396.53f, 760f, 479.76f, 760f)
                quadTo(563f, 760f, 621.5f, 701.74f)
                close()
            }
        }.build()
        return _FormatOverline!!
    }

@Suppress("ObjectPropertyName")
private var _FormatOverline: ImageVector? = null
