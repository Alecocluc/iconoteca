package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BatteryError: ImageVector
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
                lineTo(400f, 80f)
                lineTo(560f, 80f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(662.75f, 144f, 671.38f, 152.62f)
                quadTo(680f, 161.25f, 680f, 174f)
                lineTo(680f, 555f)
                quadTo(663f, 561f, 648.5f, 569.5f)
                quadTo(634f, 578f, 620f, 589f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                lineTo(553f, 820f)
                quadTo(558f, 837f, 565.5f, 851.5f)
                quadTo(573f, 866f, 584f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(340f, 820f)
                close()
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
            }
        }.build()
        return _BatteryError!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryError: ImageVector? = null
