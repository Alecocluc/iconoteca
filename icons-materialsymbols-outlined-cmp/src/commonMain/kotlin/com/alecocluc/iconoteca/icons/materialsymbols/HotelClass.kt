package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HotelClass: ImageVector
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
                moveTo(263f, 715f)
                lineTo(420f, 621f)
                lineTo(577f, 716f)
                lineTo(535f, 538f)
                lineTo(673f, 418f)
                lineTo(491f, 402f)
                lineTo(420f, 234f)
                lineTo(349f, 401f)
                lineTo(167f, 417f)
                lineTo(305f, 537f)
                lineTo(263f, 715f)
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
                moveTo(420f, 495f)
                close()
            }
        }.build()
        return _HotelClass!!
    }

@Suppress("ObjectPropertyName")
private var _HotelClass: ImageVector? = null
