package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeviceMeetingRoomRemote24: ImageVector
    get() {
        if (_DeviceMeetingRoomRemote24 != null) {
            return _DeviceMeetingRoomRemote24!!
        }
        _DeviceMeetingRoomRemote24 = ImageVector.Builder(
            name = "DeviceMeetingRoomRemote24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.07f, 3f)
                curveToRelative(-1.41f, 0f, -2.64f, 0.97f, -2.97f, 2.35f)
                lineToRelative(-0.77f, 3.18f)
                lineToRelative(0.42f, -0.03f)
                horizontalLineToRelative(4f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineTo(18f)
                horizontalLineToRelative(7.95f)
                curveToRelative(2.3f, 0f, 3.99f, -2.15f, 3.45f, -4.38f)
                lineToRelative(-2f, -8.27f)
                arcTo(3.06f, 3.06f, 0f, false, false, 16.94f, 3f)
                horizontalLineTo(7.07f)
                close()
                moveToRelative(3.42f, 17.5f)
                lineToRelative(0.01f, -0.25f)
                verticalLineTo(19f)
                horizontalLineToRelative(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(10.5f)
                close()
                moveToRelative(-4.74f, -6f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(2f, 11.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(4f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-4f)
                curveTo(2.78f, 22f, 2f, 21.22f, 2f, 20.25f)
                verticalLineToRelative(-9f)
                close()
                moveTo(3.75f, 11f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(4f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineToRelative(-9f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _DeviceMeetingRoomRemote24!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoomRemote24: ImageVector? = null
