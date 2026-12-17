package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DeviceTabletCamera: ImageVector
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
                moveTo(128f, 80f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 80f)
                close()
            }
        }.build()
        return _DeviceTabletCamera!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceTabletCamera: ImageVector? = null
