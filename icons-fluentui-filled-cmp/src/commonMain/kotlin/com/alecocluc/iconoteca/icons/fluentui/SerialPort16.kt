package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SerialPort16: ImageVector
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
                moveTo(1.08f, 7.47f)
                arcTo(2f, 2f, 0f, false, true, 3.02f, 5f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, 1.95f, 2.47f)
                lineToRelative(-0.73f, 3f)
                arcTo(2f, 2f, 0f, false, true, 12.27f, 12f)
                horizontalLineTo(3.75f)
                arcToRelative(2f, 2f, 0f, false, true, -1.95f, -1.53f)
                lineToRelative(-0.72f, -3f)
                close()
                moveTo(5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveTo(8f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(2.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveTo(7f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(2.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveTo(11f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _SerialPort16!!
    }

@Suppress("ObjectPropertyName")
private var _SerialPort16: ImageVector? = null
