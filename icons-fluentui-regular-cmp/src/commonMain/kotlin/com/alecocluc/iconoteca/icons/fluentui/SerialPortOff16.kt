package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SerialPortOff16: ImageVector
    get() {
        if (_SerialPortOff16 != null) {
            return _SerialPortOff16!!
        }
        _SerialPortOff16 = ImageVector.Builder(
            name = "SerialPortOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(11.29f, 12f)
                horizontalLineTo(3.75f)
                arcToRelative(2f, 2f, 0f, false, true, -1.95f, -1.53f)
                lineToRelative(-0.72f, -3f)
                arcTo(2f, 2f, 0f, false, true, 3.02f, 5f)
                horizontalLineTo(4.3f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(12.99f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, 1.95f, 2.47f)
                lineToRelative(-0.73f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, -0.6f, 1.01f)
                lineToRelative(-0.71f, -0.7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.34f, -0.54f)
                lineToRelative(0.73f, -3f)
                arcTo(1f, 1f, 0f, false, false, 12.99f, 6f)
                horizontalLineTo(8.12f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(13f)
                close()
                moveTo(3.02f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, -0.97f, 1.23f)
                lineToRelative(0.73f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 0.97f, 0.77f)
                horizontalLineToRelative(6.54f)
                lineTo(7.23f, 7.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.73f, -0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.06f, -0.23f)
                lineTo(5.3f, 6f)
                horizontalLineTo(3.02f)
                close()
                moveTo(6f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _SerialPortOff16!!
    }

@Suppress("ObjectPropertyName")
private var _SerialPortOff16: ImageVector? = null
