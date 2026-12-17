package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeviceMeetingRoomRemote32: ImageVector
    get() {
        if (_DeviceMeetingRoomRemote32 != null) {
            return _DeviceMeetingRoomRemote32!!
        }
        _DeviceMeetingRoomRemote32 = ImageVector.Builder(
            name = "DeviceMeetingRoomRemote32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.38f, 7.11f)
                arcTo(4.25f, 4.25f, 0f, false, true, 9.48f, 4f)
                horizontalLineToRelative(13.05f)
                curveToRelative(1.91f, 0f, 3.58f, 1.27f, 4.1f, 3.11f)
                lineToRelative(3.22f, 11.6f)
                arcTo(4.18f, 4.18f, 0f, false, true, 25.82f, 24f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(-9.5f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(4.43f)
                lineToRelative(0.95f, -3.39f)
                close()
                moveTo(14.47f, 28f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-9.5f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.17f, 0f, 0.34f, -0.03f, 0.5f)
                close()
                moveTo(4.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-2.5f, 0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 12f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 27.5f)
                verticalLineToRelative(-13f)
                close()
                moveTo(7.5f, 20f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _DeviceMeetingRoomRemote32!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoomRemote32: ImageVector? = null
