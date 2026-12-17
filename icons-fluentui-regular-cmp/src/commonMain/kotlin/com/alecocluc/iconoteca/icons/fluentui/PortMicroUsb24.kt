package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PortMicroUsb24: ImageVector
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
                moveTo(15.17f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, 0.15f)
                lineToRelative(1.82f, 1.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.36f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-0.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.36f)
                lineToRelative(1.82f, -1.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, -0.15f)
                horizontalLineToRelative(6.34f)
                close()
                moveToRelative(0f, -1.5f)
                horizontalLineTo(8.83f)
                arcToRelative(2f, 2f, 0f, false, false, -1.42f, 0.59f)
                lineTo(5.6f, 11.4f)
                arcTo(2f, 2f, 0f, false, false, 5f, 12.83f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-0.17f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.42f)
                lineTo(16.6f, 9.6f)
                arcTo(2f, 2f, 0f, false, false, 15.17f, 9f)
                close()
            }
        }.build()
        return _PortMicroUsb24!!
    }

@Suppress("ObjectPropertyName")
private var _PortMicroUsb24: ImageVector? = null
