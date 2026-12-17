package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PortMicroUsb20: ImageVector
    get() {
        if (_PortMicroUsb20 != null) {
            return _PortMicroUsb20!!
        }
        _PortMicroUsb20 = ImageVector.Builder(
            name = "PortMicroUsb20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.43f, 8.3f)
                curveToRelative(0.26f, -0.2f, 0.58f, -0.3f, 0.9f, -0.3f)
                horizontalLineToRelative(5.34f)
                curveToRelative(0.32f, 0f, 0.64f, 0.1f, 0.9f, 0.3f)
                lineToRelative(1.33f, 1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 14f, 12f)
                horizontalLineTo(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.9f, -2.7f)
                lineToRelative(1.33f, -1f)
                close()
                moveToRelative(0.9f, 0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.3f, 0.1f)
                lineToRelative(-1.33f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.3f, 0.9f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.3f, -0.9f)
                lineToRelative(-1.33f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.3f, -0.1f)
                horizontalLineTo(7.33f)
                close()
            }
        }.build()
        return _PortMicroUsb20!!
    }

@Suppress("ObjectPropertyName")
private var _PortMicroUsb20: ImageVector? = null
