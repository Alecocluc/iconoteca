package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SerialPort16: ImageVector
    get() {
        if (_SerialPort16 != null) {
            return _SerialPort16!!
        }
        _SerialPort16 = ImageVector.Builder(
            name = "SerialPort16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(8f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(2.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(7f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(2.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(11f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(3.02f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.94f, 2.47f)
                lineToRelative(0.72f, 3f)
                arcTo(2f, 2f, 0f, false, false, 3.75f, 12f)
                horizontalLineToRelative(8.52f)
                arcToRelative(2f, 2f, 0f, false, false, 1.94f, -1.53f)
                lineToRelative(0.73f, -3f)
                arcTo(2f, 2f, 0f, false, false, 12.99f, 5f)
                horizontalLineTo(3.02f)
                close()
                moveToRelative(-0.97f, 2.23f)
                arcTo(1f, 1f, 0f, false, true, 3.02f, 6f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, 0.97f, 1.24f)
                lineToRelative(-0.72f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.97f, 0.76f)
                horizontalLineTo(3.75f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, -0.77f)
                lineToRelative(-0.72f, -3f)
                close()
            }
        }.build()
        return _SerialPort16!!
    }

@Suppress("ObjectPropertyName")
private var _SerialPort16: ImageVector? = null
