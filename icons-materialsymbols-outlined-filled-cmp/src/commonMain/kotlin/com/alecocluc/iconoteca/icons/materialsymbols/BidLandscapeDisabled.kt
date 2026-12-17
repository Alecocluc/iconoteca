package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BidLandscapeDisabled: ImageVector
    get() {
        if (_BidLandscapeDisabled != null) {
            return _BidLandscapeDisabled!!
        }
        _BidLandscapeDisabled = ImageVector.Builder(
            name = "BidLandscapeDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(852f, 945f)
                lineTo(747f, 840f)
                lineTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 213f)
                lineTo(20f, 113f)
                lineTo(62f, 71f)
                lineTo(894f, 903f)
                lineTo(852f, 945f)
                close()
                moveTo(840f, 764f)
                lineTo(640f, 564f)
                lineTo(780f, 424f)
                lineTo(780f, 339f)
                lineTo(598f, 521f)
                lineTo(196f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 764f)
                close()
                moveTo(180f, 670f)
                lineTo(365f, 485f)
                lineTo(542f, 662f)
                lineTo(555f, 649f)
                lineTo(336f, 429f)
                lineTo(180f, 585f)
                lineTo(180f, 670f)
                close()
            }
        }.build()
        return _BidLandscapeDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _BidLandscapeDisabled: ImageVector? = null
