package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DeviceTablet: ImageVector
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
                moveTo(192f, 28f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 44f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 192f, 28f)
                close()
                moveTo(52f, 68f)
                horizontalLineTo(204f)
                verticalLineTo(188f)
                horizontalLineTo(52f)
                close()
                moveTo(64f, 36f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(60f)
                horizontalLineTo(52f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 64f, 36f)
                close()
                moveTo(192f, 220f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(196f)
                horizontalLineTo(204f)
                verticalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 192f, 220f)
                close()
            }
        }.build()
        return _DeviceTablet!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceTablet: ImageVector? = null
