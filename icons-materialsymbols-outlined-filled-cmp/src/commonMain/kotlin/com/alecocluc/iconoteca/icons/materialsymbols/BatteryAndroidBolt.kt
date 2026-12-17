package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryAndroidBolt: ImageVector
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
                lineTo(747f, 240f)
                lineTo(475f, 580f)
                lineTo(664f, 580f)
                lineTo(639f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(707f, 680f)
                lineTo(735f, 520f)
                lineTo(600f, 520f)
                lineTo(792f, 280f)
                lineTo(813f, 280f)
                lineTo(785f, 440f)
                lineTo(920f, 440f)
                lineTo(728f, 680f)
                lineTo(707f, 680f)
                close()
            }
        }.build()
        return _BatteryAndroidBolt!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidBolt: ImageVector? = null
