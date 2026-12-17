package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeviceMeetingRoom16: ImageVector
    get() {
        if (_DeviceMeetingRoom16 != null) {
            return _DeviceMeetingRoom16!!
        }
        _DeviceMeetingRoom16 = ImageVector.Builder(
            name = "DeviceMeetingRoom16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.74f, 3.46f)
                arcTo(2f, 2f, 0f, false, true, 4.67f, 2f)
                horizontalLineToRelative(6.66f)
                arcToRelative(2f, 2f, 0f, false, true, 1.93f, 1.46f)
                lineToRelative(1.66f, 5.9f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, -2f, 2.64f)
                horizontalLineTo(3.08f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, -2f, -2.64f)
                lineToRelative(1.66f, -5.9f)
                close()
                moveTo(4.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _DeviceMeetingRoom16!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoom16: ImageVector? = null
