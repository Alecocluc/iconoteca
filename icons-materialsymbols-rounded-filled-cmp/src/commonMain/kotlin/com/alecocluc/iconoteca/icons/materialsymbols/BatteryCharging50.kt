package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BatteryCharging50: ImageVector
    get() {
        if (_BatteryCharging50 != null) {
            return _BatteryCharging50!!
        }
        _BatteryCharging50 = ImageVector.Builder(
            name = "BatteryCharging50",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 880f)
                quadTo(297f, 880f, 288.5f, 871.5f)
                quadTo(280f, 863f, 280f, 850f)
                lineTo(280f, 174f)
                quadTo(280f, 161f, 288.5f, 152.5f)
                quadTo(297f, 144f, 310f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 110f)
                quadTo(400f, 97f, 408.5f, 88.5f)
                quadTo(417f, 80f, 430f, 80f)
                lineTo(530f, 80f)
                quadTo(543f, 80f, 551.5f, 88.5f)
                quadTo(560f, 97f, 560f, 110f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(663f, 144f, 671.5f, 152.5f)
                quadTo(680f, 161f, 680f, 174f)
                lineTo(680f, 472f)
                quadTo(680f, 485f, 671.5f, 493.5f)
                quadTo(663f, 502f, 650f, 502f)
                quadTo(637f, 502f, 628.5f, 493.5f)
                quadTo(620f, 485f, 620f, 472f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 587f)
                lineTo(472f, 587f)
                quadTo(486f, 587f, 492f, 599f)
                quadTo(498f, 611f, 491f, 623f)
                quadTo(480f, 646f, 473.5f, 670.5f)
                quadTo(467f, 695f, 467f, 721f)
                quadTo(467f, 756f, 478f, 787.5f)
                quadTo(489f, 819f, 508f, 845f)
                quadTo(516f, 856f, 510.5f, 868f)
                quadTo(505f, 880f, 492f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(660f, 760f)
                lineTo(607f, 760f)
                quadTo(598f, 760f, 593.5f, 752.5f)
                quadTo(589f, 745f, 594f, 737f)
                lineTo(686f, 590f)
                quadTo(689f, 585f, 694.5f, 586.5f)
                quadTo(700f, 588f, 700f, 594f)
                lineTo(700f, 680f)
                lineTo(753f, 680f)
                quadTo(762f, 680f, 766.5f, 687.5f)
                quadTo(771f, 695f, 766f, 703f)
                lineTo(674f, 851f)
                quadTo(671f, 856f, 665.5f, 854.5f)
                quadTo(660f, 853f, 660f, 847f)
                lineTo(660f, 760f)
                close()
            }
        }.build()
        return _BatteryCharging50!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharging50: ImageVector? = null
