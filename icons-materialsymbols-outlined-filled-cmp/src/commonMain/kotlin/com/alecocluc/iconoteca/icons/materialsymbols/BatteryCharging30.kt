package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryCharging30: ImageVector
    get() {
        if (_BatteryCharging30 != null) {
            return _BatteryCharging30!!
        }
        _BatteryCharging30 = ImageVector.Builder(
            name = "BatteryCharging30",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(660f, 873f)
                lineTo(660f, 760f)
                lineTo(580f, 760f)
                lineTo(700f, 568f)
                lineTo(700f, 680f)
                lineTo(780f, 680f)
                lineTo(660f, 873f)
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
                lineTo(680f, 507f)
                quadTo(664f, 507f, 649f, 509f)
                quadTo(634f, 511f, 620f, 516f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 667f)
                lineTo(474f, 667f)
                quadTo(471f, 680f, 469f, 693.5f)
                quadTo(467f, 707f, 467f, 721f)
                quadTo(467f, 769f, 486.5f, 810f)
                quadTo(506f, 851f, 539f, 880f)
                lineTo(310f, 880f)
                close()
            }
        }.build()
        return _BatteryCharging30!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharging30: ImageVector? = null
