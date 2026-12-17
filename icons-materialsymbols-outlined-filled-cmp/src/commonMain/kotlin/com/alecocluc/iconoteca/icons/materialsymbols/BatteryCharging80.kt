package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryCharging80: ImageVector
    get() {
        if (_BatteryCharging80 != null) {
            return _BatteryCharging80!!
        }
        _BatteryCharging80 = ImageVector.Builder(
            name = "BatteryCharging80",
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
                lineTo(400f, 80f)
                lineTo(560f, 80f)
                lineTo(560f, 144f)
                lineTo(650f, 144f)
                quadTo(663f, 144f, 671.5f, 152.5f)
                quadTo(680f, 161f, 680f, 174f)
                lineTo(680f, 507f)
                quadTo(592f, 507f, 529.5f, 569.5f)
                quadTo(467f, 632f, 467f, 721f)
                quadTo(467f, 769f, 486.5f, 810f)
                quadTo(506f, 851f, 539f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(340f, 404f)
                lineTo(620f, 404f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 404f)
                close()
                moveTo(660f, 873f)
                lineTo(660f, 760f)
                lineTo(580f, 760f)
                lineTo(700f, 568f)
                lineTo(700f, 680f)
                lineTo(780f, 680f)
                lineTo(660f, 873f)
                close()
            }
        }.build()
        return _BatteryCharging80!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharging80: ImageVector? = null
