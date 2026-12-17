package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BidLandscape: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(780f, 339f)
                lineTo(530f, 589f)
                lineTo(353f, 412f)
                lineTo(180f, 585f)
                lineTo(180f, 670f)
                lineTo(353f, 497f)
                lineTo(530f, 674f)
                lineTo(780f, 424f)
                lineTo(780f, 339f)
                close()
            }
        }.build()
        return _BidLandscape!!
    }

@Suppress("ObjectPropertyName")
private var _BidLandscape: ImageVector? = null
