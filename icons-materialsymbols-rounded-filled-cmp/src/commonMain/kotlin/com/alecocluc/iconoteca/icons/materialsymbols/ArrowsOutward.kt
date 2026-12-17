package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowsOutward: ImageVector
    get() {
        if (_ArrowsOutward != null) {
            return _ArrowsOutward!!
        }
        _ArrowsOutward = ImageVector.Builder(
            name = "ArrowsOutward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(764f, 511f)
                lineTo(510f, 511f)
                lineTo(510f, 450f)
                lineTo(764f, 450f)
                lineTo(672f, 359f)
                quadTo(663f, 350f, 663f, 338f)
                quadTo(663f, 326f, 672f, 317f)
                quadTo(681f, 308f, 694f, 308f)
                quadTo(707f, 308f, 716f, 317f)
                lineTo(858f, 460f)
                quadTo(863f, 465f, 865f, 470f)
                quadTo(867f, 475f, 867f, 481f)
                quadTo(867f, 487f, 865f, 492f)
                quadTo(863f, 497f, 858f, 502f)
                lineTo(714f, 646f)
                quadTo(705f, 655f, 693f, 655f)
                quadTo(681f, 655f, 672f, 646f)
                quadTo(663f, 637f, 663f, 624f)
                quadTo(663f, 611f, 672f, 602f)
                lineTo(764f, 511f)
                close()
                moveTo(194f, 511f)
                lineTo(287f, 603f)
                quadTo(296f, 612f, 296f, 624f)
                quadTo(296f, 636f, 287f, 645f)
                quadTo(278f, 654f, 265.5f, 654f)
                quadTo(253f, 654f, 244f, 645f)
                lineTo(101f, 502f)
                quadTo(96f, 497f, 94f, 492f)
                quadTo(92f, 487f, 92f, 481f)
                quadTo(92f, 475f, 94f, 470f)
                quadTo(96f, 465f, 101f, 460f)
                lineTo(245f, 316f)
                quadTo(254f, 307f, 266f, 307.5f)
                quadTo(278f, 308f, 287f, 317f)
                quadTo(296f, 326f, 296f, 338f)
                quadTo(296f, 350f, 287f, 359f)
                lineTo(195f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 511f)
                lineTo(194f, 511f)
                close()
            }
        }.build()
        return _ArrowsOutward!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutward: ImageVector? = null
