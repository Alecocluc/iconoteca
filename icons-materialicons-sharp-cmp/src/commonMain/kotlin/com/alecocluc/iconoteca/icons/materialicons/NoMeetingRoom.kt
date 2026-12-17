package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NoMeetingRoom: ImageVector
    get() {
        if (_NoMeetingRoom != null) {
            return _NoMeetingRoom!!
        }
        _NoMeetingRoom = ImageVector.Builder(
            name = "NoMeetingRoom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(7.88f)
                lineToRelative(2f, 2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-5f)
                verticalLineTo(3f)
                horizontalLineTo(6.12f)
                lineTo(14f, 10.88f)
                close()
                moveToRelative(-2f, 5.71f)
                verticalLineTo(13f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.29f)
                lineTo(2.41f, 2.13f)
                lineTo(1f, 3.54f)
                lineToRelative(4f, 4f)
                verticalLineTo(19f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-4.46f)
                lineTo(20.46f, 23f)
                lineToRelative(1.41f, -1.41f)
                close()
            }
        }.build()
        return _NoMeetingRoom!!
    }

@Suppress("ObjectPropertyName")
private var _NoMeetingRoom: ImageVector? = null
