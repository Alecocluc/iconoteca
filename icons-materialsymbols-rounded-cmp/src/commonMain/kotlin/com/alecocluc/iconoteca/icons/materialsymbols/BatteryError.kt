package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BatteryError: ImageVector
    get() {
        if (_BatteryError != null) {
            return _BatteryError!!
        }
        _BatteryError = ImageVector.Builder(
            name = "BatteryError",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 880f)
                quadTo(297.25f, 880f, 288.63f, 871.37f)
                quadTo(280f, 862.75f, 280f, 850f)
                lineTo(280f, 174f)
                quadTo(280f, 161.25f, 288.63f, 152.62f)
                quadTo(297.25f, 144f, 310f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 110f)
                quadTo(400f, 97.25f, 408.63f, 88.62f)
                quadTo(417.25f, 80f, 430f, 80f)
                lineTo(530f, 80f)
                quadTo(542.75f, 80f, 551.38f, 88.62f)
                quadTo(560f, 97.25f, 560f, 110f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(662.75f, 144f, 671.38f, 152.62f)
                quadTo(680f, 161.25f, 680f, 174f)
                lineTo(680f, 555f)
                quadTo(680f, 567.75f, 671.32f, 576.37f)
                quadTo(662.65f, 585f, 649.82f, 585f)
                quadTo(637f, 585f, 628.5f, 576.37f)
                quadTo(620f, 567.75f, 620f, 555f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                lineTo(552f, 820f)
                quadTo(564.75f, 820f, 573.38f, 828.68f)
                quadTo(582f, 837.35f, 582f, 850.18f)
                quadTo(582f, 863f, 573.38f, 871.5f)
                quadTo(564.75f, 880f, 552f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(340f, 820f)
                close()
                moveTo(754f, 797f)
                lineTo(691f, 859f)
                quadTo(682f, 867f, 669.9f, 867.5f)
                quadTo(657.8f, 868f, 649f, 859f)
                quadTo(640f, 850f, 640f, 838f)
                quadTo(640f, 826f, 649f, 817f)
                lineTo(712f, 754f)
                lineTo(649f, 691f)
                quadTo(640f, 682f, 640f, 670f)
                quadTo(640f, 658f, 649f, 649f)
                quadTo(658f, 640f, 670f, 640f)
                quadTo(682f, 640f, 691f, 649f)
                lineTo(754f, 712f)
                lineTo(817f, 649f)
                quadTo(826f, 640f, 838f, 640f)
                quadTo(850f, 640f, 859f, 649f)
                quadTo(868f, 658f, 867.5f, 670f)
                quadTo(867f, 682f, 859f, 691f)
                lineTo(797f, 754f)
                lineTo(859f, 817f)
                quadTo(867f, 826f, 867.5f, 838.1f)
                quadTo(868f, 850.2f, 859f, 859f)
                quadTo(850f, 868f, 838f, 867.5f)
                quadTo(826f, 867f, 817f, 859f)
                lineTo(754f, 797f)
                close()
            }
        }.build()
        return _BatteryError!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryError: ImageVector? = null
