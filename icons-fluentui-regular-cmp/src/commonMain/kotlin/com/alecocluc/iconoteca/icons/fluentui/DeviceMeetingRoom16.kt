package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeviceMeetingRoom16: ImageVector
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
                moveTo(4.67f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -1.93f, 1.46f)
                lineToRelative(-1.66f, 5.9f)
                arcToRelative(2.08f, 2.08f, 0f, false, false, 2f, 2.64f)
                horizontalLineToRelative(9.84f)
                arcToRelative(2.08f, 2.08f, 0f, false, false, 2f, -2.64f)
                lineToRelative(-1.66f, -5.9f)
                arcTo(2f, 2f, 0f, false, false, 11.33f, 2f)
                horizontalLineTo(4.67f)
                close()
                moveTo(3.7f, 3.73f)
                arcTo(1f, 1f, 0f, false, true, 4.67f, 3f)
                horizontalLineToRelative(6.66f)
                arcToRelative(1f, 1f, 0f, false, true, 0.97f, 0.73f)
                lineToRelative(1.66f, 5.9f)
                curveToRelative(0.2f, 0.69f, -0.33f, 1.37f, -1.04f, 1.37f)
                horizontalLineTo(3.08f)
                curveToRelative(-0.71f, 0f, -1.23f, -0.68f, -1.04f, -1.37f)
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
