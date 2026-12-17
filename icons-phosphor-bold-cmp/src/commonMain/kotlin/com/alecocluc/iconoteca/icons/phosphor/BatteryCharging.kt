package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BatteryCharging: ImageVector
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
                moveTo(196f, 52f)
                horizontalLineTo(28f)
                arcTo(28f, 28f, 0f, false, false, 0f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(196f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(80f)
                arcTo(28f, 28f, 0f, false, false, 196f, 52f)
                close()
                moveToRelative(4f, 124f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(28f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(196f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(56f, -72f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(142.38f, 122f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 12f)
                lineToRelative(-16f, 28f)
                arcToRelative(12f, 12f, 0f, true, true, -20.84f, -11.9f)
                lineTo(111.32f, 140f)
                horizontalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, -10.42f, -18f)
                lineToRelative(16f, -28f)
                arcTo(12f, 12f, 0f, false, true, 126.42f, 106f)
                lineToRelative(-5.74f, 10f)
                horizontalLineTo(132f)
                arcTo(12f, 12f, 0f, false, true, 142.38f, 122f)
                close()
            }
        }.build()
        return _BatteryCharging!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharging: ImageVector? = null
