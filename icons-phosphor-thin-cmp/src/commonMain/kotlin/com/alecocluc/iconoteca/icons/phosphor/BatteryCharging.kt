package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BatteryCharging: ImageVector
    get() {
        if (_BatteryCharging != null) {
            return _BatteryCharging!!
        }
        _BatteryCharging = ImageVector.Builder(
            name = "BatteryCharging",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 60f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 200f, 60f)
                close()
                moveToRelative(12f, 116f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 32f, 68f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
                moveToRelative(40f, -80f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(135.4f, 125.9f)
                arcToRelative(4f, 4f, 0f, false, true, 0.18f, 3.89f)
                lineToRelative(-16f, 32f)
                arcTo(4f, 4f, 0f, false, true, 116f, 164f)
                arcToRelative(4.12f, 4.12f, 0f, false, true, -1.79f, -0.42f)
                arcToRelative(4f, 4f, 0f, false, true, -1.79f, -5.37f)
                lineTo(125.53f, 132f)
                horizontalLineTo(100f)
                arcToRelative(4f, 4f, 0f, false, true, -3.58f, -5.79f)
                lineToRelative(16f, -32f)
                arcToRelative(4f, 4f, 0f, true, true, 7.16f, 3.58f)
                lineTo(106.47f, 124f)
                horizontalLineTo(132f)
                arcTo(4f, 4f, 0f, false, true, 135.4f, 125.9f)
                close()
            }
        }.build()
        return _BatteryCharging!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharging: ImageVector? = null
