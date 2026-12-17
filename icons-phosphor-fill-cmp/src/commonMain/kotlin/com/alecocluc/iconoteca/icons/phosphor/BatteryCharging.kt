package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BatteryCharging: ImageVector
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
                moveTo(256f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(224f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(32f)
                arcTo(24f, 24f, 0f, false, true, 8f, 176f)
                verticalLineTo(80f)
                arcTo(24f, 24f, 0f, false, true, 32f, 56f)
                horizontalLineTo(200f)
                arcTo(24f, 24f, 0f, false, true, 224f, 80f)
                close()
                moveToRelative(-85.19f, 43.79f)
                arcTo(8f, 8f, 0f, false, false, 132f, 120f)
                horizontalLineTo(112.94f)
                lineToRelative(10.22f, -20.42f)
                arcToRelative(8f, 8f, 0f, true, false, -14.32f, -7.16f)
                lineToRelative(-16f, 32f)
                arcTo(8f, 8f, 0f, false, false, 100f, 136f)
                horizontalLineToRelative(19.06f)
                lineToRelative(-10.22f, 20.42f)
                arcToRelative(8f, 8f, 0f, false, false, 14.32f, 7.16f)
                lineToRelative(16f, -32f)
                arcTo(8f, 8f, 0f, false, false, 138.81f, 123.79f)
                close()
            }
        }.build()
        return _BatteryCharging!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharging: ImageVector? = null
