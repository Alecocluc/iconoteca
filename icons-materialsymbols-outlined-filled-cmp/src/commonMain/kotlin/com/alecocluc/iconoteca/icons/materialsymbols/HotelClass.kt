package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HotelClass: ImageVector
    get() {
        if (_HotelClass != null) {
            return _HotelClass!!
        }
        _HotelClass = ImageVector.Builder(
            name = "HotelClass",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(668f, 580f)
                lineTo(840f, 432f)
                lineTo(925f, 439f)
                lineTo(736f, 601f)
                lineTo(793f, 847f)
                lineTo(719f, 802f)
                lineTo(668f, 580f)
                close()
                moveTo(575f, 291f)
                lineTo(518f, 157f)
                lineTo(550f, 80f)
                lineTo(642f, 297f)
                lineTo(575f, 291f)
                close()
                moveTo(173f, 840f)
                lineTo(238f, 559f)
                lineTo(20f, 370f)
                lineTo(308f, 345f)
                lineTo(420f, 80f)
                lineTo(532f, 345f)
                lineTo(820f, 370f)
                lineTo(602f, 559f)
                lineTo(667f, 840f)
                lineTo(420f, 691f)
                lineTo(173f, 840f)
                close()
            }
        }.build()
        return _HotelClass!!
    }

@Suppress("ObjectPropertyName")
private var _HotelClass: ImageVector? = null
