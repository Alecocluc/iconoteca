package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TrendingUp: ImageVector
    get() {
        if (_TrendingUp != null) {
            return _TrendingUp!!
        }
        _TrendingUp = ImageVector.Builder(
            name = "TrendingUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(102f, 708f)
                quadTo(93f, 699f, 93f, 686.5f)
                quadTo(93f, 674f, 102f, 665f)
                lineTo(330f, 438f)
                quadTo(346.93f, 421f, 371.97f, 421f)
                quadTo(397f, 421f, 414f, 438f)
                lineTo(539f, 563f)
                lineTo(780f, 322f)
                lineTo(683f, 322f)
                quadTo(670.25f, 322f, 661.63f, 313.32f)
                quadTo(653f, 304.65f, 653f, 291.82f)
                quadTo(653f, 279f, 661.63f, 270.5f)
                quadTo(670.25f, 262f, 683f, 262f)
                lineTo(850f, 262f)
                quadTo(862.75f, 262f, 871.38f, 270.62f)
                quadTo(880f, 279.25f, 880f, 292f)
                lineTo(880f, 459f)
                quadTo(880f, 471f, 871.73f, 480f)
                quadTo(863.46f, 489f, 851.23f, 489f)
                quadTo(839f, 489f, 830f, 480f)
                quadTo(821f, 471f, 821f, 459f)
                lineTo(821f, 366f)
                lineTo(580f, 606f)
                quadTo(563.07f, 623f, 538.03f, 623f)
                quadTo(513f, 623f, 496f, 606f)
                lineTo(371f, 482f)
                lineTo(145f, 708f)
                quadTo(136f, 717f, 123.5f, 717f)
                quadTo(111f, 717f, 102f, 708f)
                close()
            }
        }.build()
        return _TrendingUp!!
    }

@Suppress("ObjectPropertyName")
private var _TrendingUp: ImageVector? = null
