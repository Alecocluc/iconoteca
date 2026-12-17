package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DeviceTablet: ImageVector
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
                moveTo(192f, 26f)
                horizontalLineTo(64f)
                arcTo(22f, 22f, 0f, false, false, 42f, 48f)
                verticalLineTo(208f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(192f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(48f)
                arcTo(22f, 22f, 0f, false, false, 192f, 26f)
                close()
                moveTo(54f, 70f)
                horizontalLineTo(202f)
                verticalLineTo(186f)
                horizontalLineTo(54f)
                close()
                moveTo(64f, 38f)
                horizontalLineTo(192f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineTo(58f)
                horizontalLineTo(54f)
                verticalLineTo(48f)
                arcTo(10f, 10f, 0f, false, true, 64f, 38f)
                close()
                moveTo(192f, 218f)
                horizontalLineTo(64f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(198f)
                horizontalLineTo(202f)
                verticalLineToRelative(10f)
                arcTo(10f, 10f, 0f, false, true, 192f, 218f)
                close()
            }
        }.build()
        return _DeviceTablet!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceTablet: ImageVector? = null
