package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BatteryCharging: ImageVector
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
                moveTo(200f, 58f)
                horizontalLineTo(32f)
                arcTo(22f, 22f, 0f, false, false, 10f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(200f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(80f)
                arcTo(22f, 22f, 0f, false, false, 200f, 58f)
                close()
                moveToRelative(10f, 118f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(32f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(80f)
                arcTo(10f, 10f, 0f, false, true, 32f, 70f)
                horizontalLineTo(200f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                close()
                moveToRelative(44f, -80f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(137.1f, 124.85f)
                arcToRelative(6f, 6f, 0f, false, true, 0.27f, 5.83f)
                lineToRelative(-16f, 32f)
                arcToRelative(6f, 6f, 0f, true, true, -10.74f, -5.36f)
                lineTo(122.29f, 134f)
                horizontalLineTo(100f)
                arcToRelative(6f, 6f, 0f, false, true, -5.37f, -8.68f)
                lineToRelative(16f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 10.74f, 5.36f)
                lineTo(109.71f, 122f)
                horizontalLineTo(132f)
                arcTo(6f, 6f, 0f, false, true, 137.1f, 124.85f)
                close()
            }
        }.build()
        return _BatteryCharging!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharging: ImageVector? = null
