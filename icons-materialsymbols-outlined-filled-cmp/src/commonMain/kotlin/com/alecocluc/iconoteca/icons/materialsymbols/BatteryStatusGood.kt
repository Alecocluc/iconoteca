package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryStatusGood: ImageVector
    get() {
        if (_BatteryStatusGood != null) {
            return _BatteryStatusGood!!
        }
        _BatteryStatusGood = ImageVector.Builder(
            name = "BatteryStatusGood",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(638f, 833f)
                lineTo(539f, 734f)
                lineTo(581f, 692f)
                lineTo(638f, 748f)
                lineTo(779f, 607f)
                lineTo(821f, 649f)
                lineTo(638f, 833f)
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
                quadTo(672f, 507f, 665f, 507.5f)
                quadTo(658f, 508f, 651f, 509f)
                quadTo(573f, 520f, 520.5f, 580f)
                quadTo(468f, 640f, 468f, 721f)
                quadTo(468f, 767f, 486.5f, 808f)
                quadTo(505f, 849f, 539f, 880f)
                lineTo(310f, 880f)
                close()
            }
        }.build()
        return _BatteryStatusGood!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryStatusGood: ImageVector? = null
