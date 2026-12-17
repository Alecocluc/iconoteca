package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TrendingDown: ImageVector
    get() {
        if (_TrendingDown != null) {
            return _TrendingDown!!
        }
        _TrendingDown = ImageVector.Builder(
            name = "TrendingDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 660f)
                lineTo(539f, 419f)
                lineTo(414f, 544f)
                quadTo(397.07f, 561f, 372.03f, 561f)
                quadTo(347f, 561f, 330f, 544f)
                lineTo(102f, 316f)
                quadTo(93f, 307f, 93f, 294.5f)
                quadTo(93f, 282f, 102f, 273f)
                quadTo(111f, 264f, 123.5f, 264f)
                quadTo(136f, 264f, 145f, 273f)
                lineTo(371f, 500f)
                lineTo(496f, 375f)
                quadTo(512.93f, 358f, 537.97f, 358f)
                quadTo(563f, 358f, 580f, 375f)
                lineTo(821f, 616f)
                lineTo(821f, 522f)
                quadTo(821f, 509.67f, 830f, 501.34f)
                quadTo(839f, 493f, 851.23f, 493f)
                quadTo(863.46f, 493f, 871.73f, 501.34f)
                quadTo(880f, 509.67f, 880f, 522f)
                lineTo(880f, 690f)
                quadTo(880f, 702.75f, 871.38f, 711.37f)
                quadTo(862.75f, 720f, 850f, 720f)
                lineTo(683f, 720f)
                quadTo(670.25f, 720f, 661.63f, 711.32f)
                quadTo(653f, 702.65f, 653f, 689.82f)
                quadTo(653f, 677f, 661.63f, 668.5f)
                quadTo(670.25f, 660f, 683f, 660f)
                lineTo(780f, 660f)
                close()
            }
        }.build()
        return _TrendingDown!!
    }

@Suppress("ObjectPropertyName")
private var _TrendingDown: ImageVector? = null
