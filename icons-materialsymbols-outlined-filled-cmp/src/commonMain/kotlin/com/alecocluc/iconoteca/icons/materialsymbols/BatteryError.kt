package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryError: ImageVector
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
                moveTo(670f, 880f)
                lineTo(628f, 838f)
                lineTo(712f, 754f)
                lineTo(628f, 670f)
                lineTo(670f, 628f)
                lineTo(754f, 712f)
                lineTo(838f, 628f)
                lineTo(880f, 670f)
                lineTo(797f, 754f)
                lineTo(880f, 838f)
                lineTo(838f, 880f)
                lineTo(754f, 797f)
                lineTo(670f, 880f)
                close()
                moveTo(310f, 880f)
                quadTo(297f, 880f, 288.5f, 871.5f)
                quadTo(280f, 863f, 280f, 850f)
                lineTo(280f, 174f)
                quadTo(280f, 161f, 288.5f, 152.5f)
                quadTo(297f, 144f, 310f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 80f)
                lineTo(560f, 80f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(663f, 144f, 671.5f, 152.5f)
                quadTo(680f, 161f, 680f, 174f)
                lineTo(680f, 556f)
                quadTo(617f, 579f, 579.5f, 632.5f)
                quadTo(542f, 686f, 542f, 753f)
                quadTo(542f, 788f, 552.5f, 820f)
                quadTo(563f, 852f, 584f, 880f)
                lineTo(310f, 880f)
                close()
            }
        }.build()
        return _BatteryError!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryError: ImageVector? = null
