package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BatteryError: ImageVector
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
                lineTo(680f, 537f)
                quadTo(680f, 546f, 675f, 552.5f)
                quadTo(670f, 559f, 662f, 563f)
                quadTo(607f, 589f, 574.5f, 640f)
                quadTo(542f, 691f, 542f, 753f)
                quadTo(542f, 777f, 546.5f, 800f)
                quadTo(551f, 823f, 562f, 844f)
                quadTo(568f, 857f, 561.5f, 868.5f)
                quadTo(555f, 880f, 542f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(754f, 797f)
                lineTo(691f, 859f)
                quadTo(682f, 867f, 670f, 867.5f)
                quadTo(658f, 868f, 649f, 859f)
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
                quadTo(867f, 826f, 867.5f, 838f)
                quadTo(868f, 850f, 859f, 859f)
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
