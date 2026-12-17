package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BatteryChargingFull2: ImageVector
    get() {
        if (_BatteryChargingFull2 != null) {
            return _BatteryChargingFull2!!
        }
        _BatteryChargingFull2 = ImageVector.Builder(
            name = "BatteryChargingFull2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 670f)
                quadTo(108f, 670f, 99f, 661f)
                quadTo(90f, 652f, 90f, 640f)
                lineTo(90f, 320f)
                quadTo(90f, 308f, 99f, 299f)
                quadTo(108f, 290f, 120f, 290f)
                lineTo(629f, 290f)
                lineTo(581f, 350f)
                lineTo(150f, 350f)
                lineTo(150f, 610f)
                lineTo(588f, 610f)
                lineTo(577f, 670f)
                lineTo(120f, 670f)
                close()
                moveTo(679f, 670f)
                lineTo(707f, 510f)
                lineTo(581f, 510f)
                lineTo(757f, 290f)
                lineTo(761f, 290f)
                lineTo(733f, 450f)
                lineTo(859f, 450f)
                lineTo(683f, 670f)
                lineTo(679f, 670f)
                close()
                moveTo(150f, 610f)
                lineTo(150f, 350f)
                lineTo(150f, 610f)
                close()
            }
        }.build()
        return _BatteryChargingFull2!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryChargingFull2: ImageVector? = null
