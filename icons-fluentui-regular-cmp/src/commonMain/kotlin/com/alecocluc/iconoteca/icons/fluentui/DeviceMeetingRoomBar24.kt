package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeviceMeetingRoomBar24: ImageVector
    get() {
        if (_DeviceMeetingRoomBar24 != null) {
            return _DeviceMeetingRoomBar24!!
        }
        _DeviceMeetingRoomBar24 = ImageVector.Builder(
            name = "DeviceMeetingRoomBar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.25f, 17.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(6.5f)
                close()
                moveTo(18.75f, 5f)
                curveTo(20.55f, 5f, 22f, 6.46f, 22f, 8.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.8f, -1.45f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 12.75f)
                verticalLineToRelative(-4.5f)
                curveTo(2f, 6.45f, 3.46f, 5f, 5.25f, 5f)
                horizontalLineToRelative(13.5f)
                close()
                moveTo(5.25f, 6.5f)
                curveToRelative(-0.96f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.97f, 0.79f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(6.75f, 1f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveTo(12f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-5.5f, 0.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _DeviceMeetingRoomBar24!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoomBar24: ImageVector? = null
