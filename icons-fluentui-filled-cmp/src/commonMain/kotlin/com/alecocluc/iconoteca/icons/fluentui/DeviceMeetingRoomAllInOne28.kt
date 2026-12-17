package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeviceMeetingRoomAllInOne28: ImageVector
    get() {
        if (_DeviceMeetingRoomAllInOne28 != null) {
            return _DeviceMeetingRoomAllInOne28!!
        }
        _DeviceMeetingRoomAllInOne28 = ImageVector.Builder(
            name = "DeviceMeetingRoomAllInOne28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 21.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(19.5f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(1.75f)
                close()
                moveTo(21.25f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineTo(18f)
                horizontalLineTo(3f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                close()
                moveTo(14f, 7f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _DeviceMeetingRoomAllInOne28!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoomAllInOne28: ImageVector? = null
