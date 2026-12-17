package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SerialPortOff20: ImageVector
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
                lineToRelative(-0.75f, -0.76f)
                curveToRelative(0.47f, -0.17f, 0.84f, -0.56f, 0.96f, -1.07f)
                lineToRelative(0.7f, -3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 15.23f, 7f)
                horizontalLineToRelative(-6.1f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(7.1f)
                close()
                moveTo(4.77f, 7f)
                curveToRelative(-0.96f, 0f, -1.68f, 0.9f, -1.46f, 1.84f)
                lineToRelative(0.7f, 3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.47f, 13f)
                horizontalLineToRelative(6.82f)
                lineTo(8.47f, 9.17f)
                arcTo(0.5f, 0.5f, 0f, false, true, 7.5f, 9f)
                curveToRelative(0f, -0.21f, 0.14f, -0.4f, 0.33f, -0.47f)
                lineTo(6.29f, 7f)
                horizontalLineTo(4.77f)
                close()
                moveTo(7f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(-3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _SerialPortOff20!!
    }

@Suppress("ObjectPropertyName")
private var _SerialPortOff20: ImageVector? = null
