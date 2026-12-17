package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeviceMeetingRoom48: ImageVector
    get() {
        if (_DeviceMeetingRoom48 != null) {
            return _DeviceMeetingRoom48!!
        }
        _DeviceMeetingRoom48 = ImageVector.Builder(
            name = "DeviceMeetingRoom48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.7f, 6f)
                arcToRelative(5.94f, 5.94f, 0f, false, false, -5.73f, 4.4f)
                lineTo(4.21f, 28.17f)
                arcTo(6.22f, 6.22f, 0f, false, false, 10.22f, 36f)
                horizontalLineToRelative(27.56f)
                arcToRelative(6.22f, 6.22f, 0f, false, false, 6f, -7.83f)
                lineTo(39.04f, 10.4f)
                arcTo(5.94f, 5.94f, 0f, false, false, 33.29f, 6f)
                horizontalLineTo(14.71f)
                close()
                moveToRelative(-3.31f, 5.05f)
                arcTo(3.44f, 3.44f, 0f, false, true, 14.7f, 8.5f)
                horizontalLineToRelative(18.58f)
                arcToRelative(3.44f, 3.44f, 0f, false, true, 3.32f, 2.55f)
                lineToRelative(4.76f, 17.77f)
                arcToRelative(3.72f, 3.72f, 0f, false, true, -3.6f, 4.68f)
                horizontalLineTo(10.23f)
                arcToRelative(3.72f, 3.72f, 0f, false, true, -3.59f, -4.68f)
                lineToRelative(4.76f, -17.77f)
                close()
                moveTo(13.25f, 38f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(21.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-21.5f)
                close()
            }
        }.build()
        return _DeviceMeetingRoom48!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoom48: ImageVector? = null
