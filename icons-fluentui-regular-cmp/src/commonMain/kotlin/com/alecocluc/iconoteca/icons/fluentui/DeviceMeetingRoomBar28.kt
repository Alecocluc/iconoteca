package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeviceMeetingRoomBar28: ImageVector
    get() {
        if (_DeviceMeetingRoomBar28 != null) {
            return _DeviceMeetingRoomBar28!!
        }
        _DeviceMeetingRoomBar28 = ImageVector.Builder(
            name = "DeviceMeetingRoomBar28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(8.5f)
                close()
                moveToRelative(4f, -16f)
                arcTo(3.75f, 3.75f, 0f, false, true, 26f, 9.75f)
                verticalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 20f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 16.25f)
                verticalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 6f)
                horizontalLineToRelative(16.5f)
                close()
                moveTo(5.75f, 7.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.24f, 1.01f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(16.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(5.75f)
                close()
                moveTo(14f, 9f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(-7f, 1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _DeviceMeetingRoomBar28!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoomBar28: ImageVector? = null
