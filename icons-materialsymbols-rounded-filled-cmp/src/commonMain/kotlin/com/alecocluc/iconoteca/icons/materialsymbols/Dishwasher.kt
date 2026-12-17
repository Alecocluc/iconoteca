package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Dishwasher: ImageVector
    get() {
        if (_Dishwasher != null) {
            return _Dishwasher!!
        }
        _Dishwasher = ImageVector.Builder(
            name = "Dishwasher",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 400f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 400f)
                lineTo(180f, 400f)
                close()
                moveTo(480f, 693f)
                quadTo(451f, 693f, 430.5f, 672.5f)
                quadTo(410f, 652f, 410f, 623f)
                quadTo(410f, 609f, 414.5f, 594.5f)
                quadTo(419f, 580f, 428f, 563f)
                quadTo(437f, 546f, 447f, 531f)
                quadTo(457f, 516f, 468f, 501f)
                quadTo(473f, 494f, 480f, 494f)
                quadTo(487f, 494f, 492f, 501f)
                quadTo(503f, 516f, 513f, 531f)
                quadTo(523f, 546f, 532f, 563f)
                quadTo(541f, 580f, 545.5f, 594.5f)
                quadTo(550f, 609f, 550f, 623f)
                quadTo(550f, 652f, 529.5f, 672.5f)
                quadTo(509f, 693f, 480f, 693f)
                close()
                moveTo(721f, 281f)
                quadTo(730f, 272f, 730f, 260f)
                quadTo(730f, 248f, 721f, 239f)
                quadTo(712f, 230f, 700f, 230f)
                quadTo(688f, 230f, 679f, 239f)
                quadTo(670f, 248f, 670f, 260f)
                quadTo(670f, 272f, 679f, 281f)
                quadTo(688f, 290f, 700f, 290f)
                quadTo(712f, 290f, 721f, 281f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _Dishwasher!!
    }

@Suppress("ObjectPropertyName")
private var _Dishwasher: ImageVector? = null
