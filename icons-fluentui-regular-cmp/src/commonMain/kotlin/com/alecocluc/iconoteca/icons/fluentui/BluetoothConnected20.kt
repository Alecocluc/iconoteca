package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BluetoothConnected20: ImageVector
    get() {
        if (_BluetoothConnected20 != null) {
            return _BluetoothConnected20!!
        }
        _BluetoothConnected20 = ImageVector.Builder(
            name = "BluetoothConnected20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.3f, 2.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.55f, 0.1f)
                lineToRelative(4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.02f, 0.74f)
                lineTo(10.26f, 10f)
                lineToRelative(3.57f, 3.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.02f, 0.73f)
                lineToRelative(-4f, 4f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 17.5f)
                verticalLineToRelative(-6.4f)
                lineToRelative(-3.17f, 2.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.66f, -0.76f)
                lineTo(8.74f, 10f)
                lineTo(5.17f, 6.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, -0.76f)
                lineTo(9f, 8.9f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.2f, 0.12f, -0.38f, 0.3f, -0.46f)
                close()
                moveToRelative(0.7f, 9.06f)
                verticalLineToRelative(5.2f)
                lineToRelative(2.77f, -2.78f)
                lineTo(10f, 11.1f)
                close()
                moveToRelative(0f, -2.2f)
                lineToRelative(2.77f, -2.42f)
                lineTo(10f, 3.7f)
                verticalLineTo(8.9f)
                close()
                moveToRelative(7f, 1.1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(3f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _BluetoothConnected20!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothConnected20: ImageVector? = null
