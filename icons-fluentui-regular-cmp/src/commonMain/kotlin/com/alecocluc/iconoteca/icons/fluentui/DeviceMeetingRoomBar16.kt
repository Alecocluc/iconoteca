package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeviceMeetingRoomBar16: ImageVector
    get() {
        if (_DeviceMeetingRoomBar16 != null) {
            return _DeviceMeetingRoomBar16!!
        }
        _DeviceMeetingRoomBar16 = ImageVector.Builder(
            name = "DeviceMeetingRoomBar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(2f, -9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.49f, -2.24f)
                lineTo(1f, 8.5f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-9f, 1f)
                curveTo(2.67f, 4f, 2f, 4.67f, 2f, 5.5f)
                verticalLineToRelative(3.15f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3.5f, 10f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(8f, 5f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-4f, 0.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _DeviceMeetingRoomBar16!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoomBar16: ImageVector? = null
