package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeviceMeetingRoom28: ImageVector
    get() {
        if (_DeviceMeetingRoom28 != null) {
            return _DeviceMeetingRoom28!!
        }
        _DeviceMeetingRoom28 = ImageVector.Builder(
            name = "DeviceMeetingRoom28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.35f, 3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.38f, 2.58f)
                lineTo(2.14f, 15.95f)
                arcTo(4f, 4f, 0f, false, false, 6f, 21f)
                horizontalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 3.86f, -5.05f)
                lineTo(23.03f, 5.58f)
                arcTo(3.5f, 3.5f, 0f, false, false, 19.65f, 3f)
                horizontalLineTo(8.35f)
                close()
                moveTo(6.42f, 5.97f)
                arcTo(2f, 2f, 0f, false, true, 8.35f, 4.5f)
                horizontalLineToRelative(11.3f)
                arcToRelative(2f, 2f, 0f, false, true, 1.93f, 1.47f)
                lineToRelative(2.83f, 10.37f)
                arcTo(2.5f, 2.5f, 0f, false, true, 22f, 19.5f)
                horizontalLineTo(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.4f, -3.16f)
                lineTo(6.41f, 5.97f)
                close()
                moveTo(7.75f, 22.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineTo(7.75f)
                close()
            }
        }.build()
        return _DeviceMeetingRoom28!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoom28: ImageVector? = null
