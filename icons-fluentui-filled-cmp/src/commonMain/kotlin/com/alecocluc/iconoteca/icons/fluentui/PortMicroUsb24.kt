package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PortMicroUsb24: ImageVector
    get() {
        if (_PortMicroUsb24 != null) {
            return _PortMicroUsb24!!
        }
        _PortMicroUsb24 = ImageVector.Builder(
            name = "PortMicroUsb24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 12.83f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-0.17f)
                arcToRelative(2f, 2f, 0f, false, true, 0.59f, -1.42f)
                lineToRelative(1.82f, -1.82f)
                arcTo(2f, 2f, 0f, false, true, 8.83f, 9f)
                horizontalLineToRelative(6.34f)
                arcToRelative(2f, 2f, 0f, false, true, 1.42f, 0.59f)
                lineToRelative(1.82f, 1.82f)
                arcToRelative(2f, 2f, 0f, false, true, 0.59f, 1.42f)
                close()
            }
        }.build()
        return _PortMicroUsb24!!
    }

@Suppress("ObjectPropertyName")
private var _PortMicroUsb24: ImageVector? = null
