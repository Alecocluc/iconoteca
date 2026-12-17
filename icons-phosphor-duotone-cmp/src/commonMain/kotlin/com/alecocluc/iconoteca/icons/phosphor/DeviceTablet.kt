package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DeviceTablet: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 64f)
                verticalLineTo(192f)
                horizontalLineTo(48f)
                verticalLineTo(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 24f)
                horizontalLineTo(64f)
                arcTo(24f, 24f, 0f, false, false, 40f, 48f)
                verticalLineTo(208f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(48f)
                arcTo(24f, 24f, 0f, false, false, 192f, 24f)
                close()
                moveTo(56f, 72f)
                horizontalLineTo(200f)
                verticalLineTo(184f)
                horizontalLineTo(56f)
                close()
                moveToRelative(8f, -32f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(8f)
                horizontalLineTo(56f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, true, 64f, 40f)
                close()
                moveTo(192f, 216f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineToRelative(-8f)
                horizontalLineTo(200f)
                verticalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, true, 192f, 216f)
                close()
            }
        }.build()
        return _DeviceTablet!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceTablet: ImageVector? = null
