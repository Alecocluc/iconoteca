package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BatteryPlus: ImageVector
    get() {
        if (_BatteryPlus != null) {
            return _BatteryPlus!!
        }
        _BatteryPlus = ImageVector.Builder(
            name = "BatteryPlus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 820f)
                close()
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
                lineTo(680f, 507f)
                quadTo(664f, 507f, 649f, 509f)
                quadTo(634f, 511f, 620f, 516f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 820f)
                lineTo(492f, 820f)
                quadTo(501f, 837f, 513f, 852f)
                quadTo(525f, 867f, 539f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(655f, 880f)
                lineTo(655f, 755f)
                lineTo(535f, 755f)
                lineTo(535f, 695f)
                lineTo(655f, 695f)
                lineTo(655f, 575f)
                lineTo(715f, 575f)
                lineTo(715f, 695f)
                lineTo(840f, 695f)
                lineTo(840f, 755f)
                lineTo(715f, 755f)
                lineTo(715f, 880f)
                lineTo(655f, 880f)
                close()
            }
        }.build()
        return _BatteryPlus!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryPlus: ImageVector? = null
