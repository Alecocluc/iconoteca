package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BatteryFull: ImageVector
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
                moveTo(180f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-40f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-40f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(60f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(192f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _BatteryFull!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryFull: ImageVector? = null
