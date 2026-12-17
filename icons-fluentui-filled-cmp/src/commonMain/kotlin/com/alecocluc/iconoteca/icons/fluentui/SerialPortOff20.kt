package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SerialPortOff20: ImageVector
    get() {
        if (_SerialPortOff20 != null) {
            return _SerialPortOff20!!
        }
        _SerialPortOff20 = ImageVector.Builder(
            name = "SerialPortOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(13.29f, 14f)
                horizontalLineTo(5.47f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.44f, -1.93f)
                lineToRelative(-0.7f, -3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.78f, 6f)
                horizontalLineToRelative(0.52f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(15.23f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.44f, 3.07f)
                lineToRelative(-0.7f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.19f, 1.6f)
                lineTo(8.12f, 6f)
                horizontalLineToRelative(7.11f)
                close()
                moveTo(7f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(-3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(1.83f, 0.03f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.64f, 0.64f)
                lineToRelative(-0.64f, -0.64f)
                close()
                moveTo(12f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
            }
        }.build()
        return _SerialPortOff20!!
    }

@Suppress("ObjectPropertyName")
private var _SerialPortOff20: ImageVector? = null
