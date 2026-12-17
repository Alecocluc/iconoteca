package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeviceMeetingRoom20: ImageVector
    get() {
        if (_DeviceMeetingRoom20 != null) {
            return _DeviceMeetingRoom20!!
        }
        _DeviceMeetingRoom20 = ImageVector.Builder(
            name = "DeviceMeetingRoom20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.66f, 4.95f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.1f, 3f)
                horizontalLineToRelative(7.8f)
                curveToRelative(1.17f, 0f, 2.18f, 0.8f, 2.44f, 1.95f)
                lineToRelative(1.6f, 7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15.48f, 15f)
                horizontalLineTo(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.43f, -3.05f)
                lineToRelative(1.59f, -7f)
                close()
                moveTo(5.5f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _DeviceMeetingRoom20!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMeetingRoom20: ImageVector? = null
