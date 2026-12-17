package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BluetoothDisabled20: ImageVector
    get() {
        if (_BluetoothDisabled20 != null) {
            return _BluetoothDisabled20!!
        }
        _BluetoothDisabled20 = ImageVector.Builder(
            name = "BluetoothDisabled20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.5f, 14.2f)
                lineToRelative(3.65f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(9f, 9.71f)
                verticalLineToRelative(0.06f)
                lineToRelative(-3.83f, 3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.66f, 0.76f)
                lineTo(9f, 11.1f)
                verticalLineToRelative(6.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineToRelative(3.65f, -3.64f)
                close()
                moveToRelative(0.33f, -7.32f)
                lineToRelative(-2.58f, 2.25f)
                lineToRelative(-0.7f, -0.7f)
                lineToRelative(2.22f, -1.95f)
                lineTo(10f, 3.7f)
                verticalLineToRelative(4.17f)
                lineToRelative(-1f, -1f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.85f, -0.35f)
                lineToRelative(4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.02f, 0.73f)
                close()
                moveTo(10f, 11.1f)
                lineToRelative(2.77f, 2.42f)
                lineTo(10f, 16.3f)
                verticalLineTo(11.1f)
                close()
            }
        }.build()
        return _BluetoothDisabled20!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothDisabled20: ImageVector? = null
