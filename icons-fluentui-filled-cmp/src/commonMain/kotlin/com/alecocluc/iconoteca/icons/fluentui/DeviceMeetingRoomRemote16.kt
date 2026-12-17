package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeviceMeetingRoomRemote16: ImageVector
    get() {
        if (_DeviceMeetingRoomRemote16 != null) {
            return _DeviceMeetingRoomRemote16!!
        }
        _DeviceMeetingRoomRemote16 = ImageVector.Builder(
            name = "DeviceMeetingRoomRemote16",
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
                lineTo(2.31f, 5f)
                lineTo(2.5f, 5f)
                horizontalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 7.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(5.9f)
                arcToRelative(2.08f, 2.08f, 0f, false, false, 2.01f, -2.64f)
                lineToRelative(-1.66f, -5.9f)
                arcTo(2f, 2f, 0f, false, false, 11.34f, 2f)
                horizontalLineTo(4.67f)
                close()
                moveToRelative(2.28f, 12f)
                curveToRelative(0.04f, -0.16f, 0.05f, -0.33f, 0.05f, -0.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(6.95f)
                close()
                moveTo(3.5f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(1f, 7.5f)
                curveTo(1f, 6.67f, 1.67f, 6f, 2.5f, 6f)
                horizontalLineToRelative(2f)
                curveTo(5.33f, 6f, 6f, 6.67f, 6f, 7.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 13.5f)
                verticalLineToRelative(-6f)
                close()
                moveTo(2.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _DeviceMeetingRoomRemote16!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoomRemote16: ImageVector? = null
