package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BidLandscape: ImageVector
    get() {
        if (_BidLandscape != null) {
            return _BidLandscape!!
        }
        _BidLandscape = ImageVector.Builder(
            name = "BidLandscape",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(180f, 670f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 424f)
                lineTo(551f, 653f)
                quadTo(542f, 662f, 530f, 662f)
                quadTo(518f, 662f, 509f, 653f)
                lineTo(353f, 497f)
                lineTo(180f, 670f)
                close()
                moveTo(180f, 585f)
                lineTo(332f, 433f)
                quadTo(341f, 424f, 353f, 424f)
                quadTo(365f, 424f, 374f, 433f)
                lineTo(530f, 589f)
                lineTo(780f, 339f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 585f)
                close()
                moveTo(180f, 424f)
                lineTo(180f, 339f)
                lineTo(180f, 589f)
                lineTo(180f, 412f)
                lineTo(180f, 670f)
                lineTo(180f, 497f)
                lineTo(180f, 674f)
                lineTo(180f, 424f)
                close()
                moveTo(180f, 585f)
                lineTo(180f, 180f)
                lineTo(180f, 589f)
                lineTo(180f, 412f)
                lineTo(180f, 585f)
                close()
                moveTo(180f, 670f)
                lineTo(180f, 497f)
                lineTo(180f, 674f)
                lineTo(180f, 424f)
                lineTo(180f, 780f)
                lineTo(180f, 670f)
                close()
            }
        }.build()
        return _BidLandscape!!
    }

@Suppress("ObjectPropertyName")
private var _BidLandscape: ImageVector? = null
