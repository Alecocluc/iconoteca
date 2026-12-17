package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TrendingFlat: ImageVector
    get() {
        if (_TrendingFlat != null) {
            return _TrendingFlat!!
        }
        _TrendingFlat = ImageVector.Builder(
            name = "TrendingFlat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(765f, 511f)
                lineTo(150f, 511f)
                quadTo(137f, 511f, 128.5f, 502.5f)
                quadTo(120f, 494f, 120f, 481f)
                quadTo(120f, 468f, 128.5f, 459.5f)
                quadTo(137f, 451f, 150f, 451f)
                lineTo(766f, 451f)
                lineTo(681f, 366f)
                quadTo(672f, 357f, 672f, 345f)
                quadTo(672f, 333f, 681f, 324f)
                quadTo(690f, 315f, 702f, 315f)
                quadTo(714f, 315f, 723f, 324f)
                lineTo(859f, 460f)
                quadTo(868f, 469f, 868f, 481f)
                quadTo(868f, 493f, 859f, 502f)
                lineTo(723f, 638f)
                quadTo(714f, 647f, 702f, 647f)
                quadTo(690f, 647f, 681f, 638f)
                quadTo(672f, 629f, 672f, 616.5f)
                quadTo(672f, 604f, 681f, 595f)
                lineTo(765f, 511f)
                close()
            }
        }.build()
        return _TrendingFlat!!
    }

@Suppress("ObjectPropertyName")
private var _TrendingFlat: ImageVector? = null
