package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BatteryChargingVertical: ImageVector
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
                moveTo(147.4f, 133.9f)
                arcToRelative(4f, 4f, 0f, false, true, 0.18f, 3.89f)
                lineToRelative(-16f, 32f)
                arcTo(4f, 4f, 0f, false, true, 128f, 172f)
                arcToRelative(4.12f, 4.12f, 0f, false, true, -1.79f, -0.42f)
                arcToRelative(4f, 4f, 0f, false, true, -1.79f, -5.37f)
                lineTo(137.53f, 140f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, -3.58f, -5.79f)
                lineToRelative(16f, -32f)
                arcToRelative(4f, 4f, 0f, true, true, 7.16f, 3.58f)
                lineTo(118.47f, 132f)
                horizontalLineTo(144f)
                arcTo(4f, 4f, 0f, false, true, 147.4f, 133.9f)
                close()
                moveTo(96f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveTo(196f, 56f)
                verticalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(80f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 80f, 36f)
                horizontalLineToRelative(96f)
                arcTo(20f, 20f, 0f, false, true, 196f, 56f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 68f, 56f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                close()
            }
        }.build()
        return _BatteryChargingVertical!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryChargingVertical: ImageVector? = null
