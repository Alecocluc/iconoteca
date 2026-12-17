package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeviceMeetingRoom32: ImageVector
    get() {
        if (_DeviceMeetingRoom32 != null) {
            return _DeviceMeetingRoom32!!
        }
        _DeviceMeetingRoom32 = ImageVector.Builder(
            name = "DeviceMeetingRoom32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.47f, 4f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.1f, 3.11f)
                lineToRelative(-3.22f, 11.6f)
                arcTo(4.18f, 4.18f, 0f, false, false, 6.18f, 24f)
                horizontalLineToRelative(19.64f)
                arcToRelative(4.18f, 4.18f, 0f, false, false, 4.03f, -5.3f)
                lineTo(26.63f, 7.11f)
                arcTo(4.25f, 4.25f, 0f, false, false, 22.53f, 4f)
                horizontalLineTo(9.47f)
                close()
                moveTo(7.3f, 7.65f)
                arcTo(2.25f, 2.25f, 0f, false, true, 9.47f, 6f)
                horizontalLineToRelative(13.06f)
                curveToRelative(1.01f, 0f, 1.9f, 0.67f, 2.17f, 1.65f)
                lineToRelative(3.22f, 11.59f)
                arcToRelative(2.18f, 2.18f, 0f, false, true, -2.1f, 2.76f)
                horizontalLineTo(6.18f)
                arcToRelative(2.18f, 2.18f, 0f, false, true, -2.1f, -2.76f)
                lineTo(7.3f, 7.64f)
                close()
                moveTo(8f, 26f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _DeviceMeetingRoom32!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoom32: ImageVector? = null
