package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BatteryChargingVertical: ImageVector
    get() {
        if (_BatteryChargingVertical != null) {
            return _BatteryChargingVertical!!
        }
        _BatteryChargingVertical = ImageVector.Builder(
            name = "BatteryChargingVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 32f)
                horizontalLineTo(80f)
                arcTo(24f, 24f, 0f, false, false, 56f, 56f)
                verticalLineTo(224f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(56f)
                arcTo(24f, 24f, 0f, false, false, 176f, 32f)
                close()
                moveTo(151.16f, 139.58f)
                lineToRelative(-16f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -14.32f, -7.16f)
                lineTo(131.06f, 144f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, -11.58f)
                lineToRelative(16f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, 14.32f, 7.16f)
                lineTo(124.94f, 128f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 7.16f, 11.58f)
                close()
                moveTo(88f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 88f, 8f)
                close()
            }
        }.build()
        return _BatteryChargingVertical!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryChargingVertical: ImageVector? = null
