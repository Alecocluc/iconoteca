package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DeviceTablet: ImageVector
    get() {
        if (_DeviceTablet != null) {
            return _DeviceTablet!!
        }
        _DeviceTablet = ImageVector.Builder(
            name = "DeviceTablet",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 20f)
                horizontalLineTo(64f)
                arcTo(28f, 28f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(192f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(48f)
                arcTo(28f, 28f, 0f, false, false, 192f, 20f)
                close()
                moveTo(60f, 84f)
                horizontalLineTo(196f)
                verticalLineToRelative(88f)
                horizontalLineTo(60f)
                close()
                moveToRelative(4f, -40f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(60f)
                horizontalLineTo(60f)
                verticalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 64f, 44f)
                close()
                moveTo(192f, 212f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(196f)
                horizontalLineTo(196f)
                verticalLineToRelative(12f)
                arcTo(4f, 4f, 0f, false, true, 192f, 212f)
                close()
            }
        }.build()
        return _DeviceTablet!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceTablet: ImageVector? = null
