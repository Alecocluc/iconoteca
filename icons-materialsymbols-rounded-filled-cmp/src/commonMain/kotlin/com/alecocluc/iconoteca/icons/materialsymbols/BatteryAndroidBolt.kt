package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BatteryAndroidBolt: ImageVector
    get() {
        if (_BatteryAndroidBolt != null) {
            return _BatteryAndroidBolt!!
        }
        _BatteryAndroidBolt = ImageVector.Builder(
            name = "BatteryAndroidBolt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 720f)
                quadTo(92f, 720f, 66f, 694f)
                quadTo(40f, 668f, 40f, 630f)
                lineTo(40f, 330f)
                quadTo(40f, 292f, 66f, 266f)
                quadTo(92f, 240f, 130f, 240f)
                lineTo(685f, 240f)
                quadTo(704f, 240f, 712f, 257f)
                quadTo(720f, 274f, 708f, 289f)
                lineTo(514f, 531f)
                quadTo(502f, 546f, 510f, 563f)
                quadTo(518f, 580f, 537f, 580f)
                lineTo(664f, 580f)
                lineTo(643f, 695f)
                quadTo(641f, 706f, 633f, 713f)
                quadTo(625f, 720f, 614f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(719f, 691f)
                quadTo(715f, 696f, 710f, 693.5f)
                quadTo(705f, 691f, 706f, 685f)
                lineTo(735f, 520f)
                lineTo(631f, 520f)
                quadTo(621f, 520f, 617f, 512f)
                quadTo(613f, 504f, 619f, 496f)
                lineTo(801f, 269f)
                quadTo(805f, 264f, 810f, 266.5f)
                quadTo(815f, 269f, 814f, 275f)
                lineTo(785f, 440f)
                lineTo(889f, 440f)
                quadTo(899f, 440f, 903f, 448f)
                quadTo(907f, 456f, 901f, 464f)
                lineTo(719f, 691f)
                close()
            }
        }.build()
        return _BatteryAndroidBolt!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidBolt: ImageVector? = null
