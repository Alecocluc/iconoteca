package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BatteryCharging: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 32f, 64f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, true, 216f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 56f)
                horizontalLineTo(32f)
                arcTo(24f, 24f, 0f, false, false, 8f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(200f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(80f)
                arcTo(24f, 24f, 0f, false, false, 200f, 56f)
                close()
                moveToRelative(8f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveToRelative(48f, -80f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(138.81f, 123.79f)
                arcToRelative(8f, 8f, 0f, false, true, 0.35f, 7.79f)
                lineToRelative(-16f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -14.32f, -7.16f)
                lineTo(119.06f, 136f)
                horizontalLineTo(100f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, -11.58f)
                lineToRelative(16f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, 14.32f, 7.16f)
                lineTo(112.94f, 120f)
                horizontalLineTo(132f)
                arcTo(8f, 8f, 0f, false, true, 138.81f, 123.79f)
                close()
            }
        }.build()
        return _BatteryCharging!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryCharging: ImageVector? = null
