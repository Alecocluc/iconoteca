package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeviceMeetingRoomRemote16: ImageVector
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
                moveTo(2.74f, 3.46f)
                arcTo(2f, 2f, 0f, false, true, 4.67f, 2f)
                horizontalLineToRelative(6.67f)
                arcToRelative(2f, 2f, 0f, false, true, 1.92f, 1.46f)
                lineToRelative(1.66f, 5.9f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, -2f, 2.64f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(5.92f)
                curveToRelative(0.71f, 0f, 1.23f, -0.68f, 1.04f, -1.37f)
                lineToRelative(-1.66f, -5.9f)
                arcToRelative(1f, 1f, 0f, false, false, -0.96f, -0.73f)
                horizontalLineTo(4.67f)
                arcToRelative(1f, 1f, 0f, false, false, -0.96f, 0.73f)
                lineTo(3.35f, 5f)
                horizontalLineTo(2.3f)
                lineToRelative(0.44f, -1.54f)
                close()
                moveTo(6.95f, 14f)
                horizontalLineToRelative(4.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(7f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.17f, -0.02f, 0.34f, -0.05f, 0.5f)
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
