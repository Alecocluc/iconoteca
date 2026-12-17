package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AreaChart: ImageVector
    get() {
        if (_AreaChart != null) {
            return _AreaChart!!
        }
        _AreaChart = ImageVector.Builder(
            name = "AreaChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 690f)
                lineTo(521f, 440f)
                quadTo(501f, 424f, 475.5f, 427.5f)
                quadTo(450f, 431f, 435f, 452f)
                lineTo(330f, 597f)
                quadTo(322f, 608f, 309.5f, 609.5f)
                quadTo(297f, 611f, 287f, 603f)
                lineTo(120f, 469f)
                lineTo(120f, 340f)
                quadTo(120f, 321f, 136.5f, 313f)
                quadTo(153f, 305f, 168f, 316f)
                lineTo(280f, 400f)
                lineTo(443f, 172f)
                quadTo(458f, 151f, 483.5f, 147f)
                quadTo(509f, 143f, 529f, 160f)
                lineTo(680f, 280f)
                lineTo(780f, 280f)
                quadTo(805f, 280f, 822.5f, 297.5f)
                quadTo(840f, 315f, 840f, 340f)
                lineTo(840f, 690f)
                close()
                moveTo(120f, 800f)
                lineTo(120f, 546f)
                lineTo(275f, 670f)
                quadTo(295f, 686f, 320.5f, 682.5f)
                quadTo(346f, 679f, 361f, 658f)
                lineTo(466f, 513f)
                quadTo(474f, 502f, 486.5f, 500.5f)
                quadTo(499f, 499f, 509f, 507f)
                lineTo(840f, 766f)
                lineTo(840f, 800f)
                lineTo(120f, 800f)
                close()
            }
        }.build()
        return _AreaChart!!
    }

@Suppress("ObjectPropertyName")
private var _AreaChart: ImageVector? = null
