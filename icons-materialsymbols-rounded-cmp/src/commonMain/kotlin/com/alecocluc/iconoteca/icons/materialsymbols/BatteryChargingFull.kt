package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BatteryChargingFull: ImageVector
    get() {
        if (_BatteryChargingFull != null) {
            return _BatteryChargingFull!!
        }
        _BatteryChargingFull = ImageVector.Builder(
            name = "BatteryChargingFull",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(660f, 760f)
                lineTo(607f, 760f)
                quadTo(597.61f, 760f, 593.3f, 752.5f)
                quadTo(589f, 745f, 594f, 737f)
                lineTo(686f, 590f)
                quadTo(689f, 585f, 694.5f, 586.5f)
                quadTo(700f, 588f, 700f, 594f)
                lineTo(700f, 680f)
                lineTo(753f, 680f)
                quadTo(762.39f, 680f, 766.7f, 687.5f)
                quadTo(771f, 695f, 766f, 703f)
                lineTo(674f, 851f)
                quadTo(671f, 856f, 665.5f, 854.5f)
                quadTo(660f, 853f, 660f, 847f)
                lineTo(660f, 760f)
                close()
                moveTo(340f, 820f)
                close()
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
                lineTo(680f, 472f)
                quadTo(680f, 484.75f, 671.32f, 493.37f)
                quadTo(662.65f, 502f, 649.82f, 502f)
                quadTo(637f, 502f, 628.5f, 493.37f)
                quadTo(620f, 484.75f, 620f, 472f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                lineTo(509f, 820f)
                quadTo(521.75f, 820f, 530.38f, 828.68f)
                quadTo(539f, 837.35f, 539f, 850.18f)
                quadTo(539f, 863f, 530.38f, 871.5f)
                quadTo(521.75f, 880f, 509f, 880f)
                lineTo(310f, 880f)
                close()
            }
        }.build()
        return _BatteryChargingFull!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryChargingFull: ImageVector? = null
