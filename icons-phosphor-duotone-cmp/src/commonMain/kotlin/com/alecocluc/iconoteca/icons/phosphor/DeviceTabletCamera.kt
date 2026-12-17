package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DeviceTabletCamera: ImageVector
    get() {
        if (_DeviceTabletCamera != null) {
            return _DeviceTabletCamera!!
        }
        _DeviceTabletCamera = ImageVector.Builder(
            name = "DeviceTabletCamera",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 64f, 32f)
                horizontalLineTo(192f)
                arcTo(16f, 16f, 0f, false, true, 208f, 48f)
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
                moveToRelative(8f, 184f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveTo(140f, 68f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 140f, 68f)
                close()
            }
        }.build()
        return _DeviceTabletCamera!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceTabletCamera: ImageVector? = null
