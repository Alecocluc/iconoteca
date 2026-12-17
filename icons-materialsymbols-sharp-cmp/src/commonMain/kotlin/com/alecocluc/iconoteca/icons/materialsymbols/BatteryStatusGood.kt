package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BatteryStatusGood: ImageVector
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
                moveTo(340f, 820f)
                close()
                moveTo(280f, 880f)
                lineTo(280f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 80f)
                lineTo(560f, 80f)
                lineTo(560f, 144f)
                lineTo(680f, 144f)
                lineTo(680f, 507f)
                quadTo(664f, 507f, 649f, 509f)
                quadTo(634f, 511f, 620f, 516f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                lineTo(492f, 820f)
                quadTo(501f, 837f, 513f, 852f)
                quadTo(525f, 867f, 539f, 880f)
                lineTo(280f, 880f)
                close()
            }
        }.build()
        return _BatteryStatusGood!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryStatusGood: ImageVector? = null
