package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PortUsbC24: ImageVector
    get() {
        if (_PortUsbC24 != null) {
            return _PortUsbC24!!
        }
        _PortUsbC24 = ImageVector.Builder(
            name = "PortUsbC24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 10.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                horizontalLineTo(8f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                horizontalLineToRelative(8f)
                close()
                moveTo(16f, 9f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _PortUsbC24!!
    }

@Suppress("ObjectPropertyName")
private var _PortUsbC24: ImageVector? = null
