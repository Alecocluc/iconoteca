package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BatteryFull: ImageVector
    get() {
        if (_BatteryFull != null) {
            return _BatteryFull!!
        }
        _BatteryFull = ImageVector.Builder(
            name = "BatteryFull",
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
                moveTo(182f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-40f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-40f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(62f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(192f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _BatteryFull!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryFull: ImageVector? = null
