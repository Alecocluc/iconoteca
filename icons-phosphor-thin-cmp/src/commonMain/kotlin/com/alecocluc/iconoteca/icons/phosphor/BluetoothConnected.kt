package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BluetoothConnected: ImageVector
    get() {
        if (_BluetoothConnected != null) {
            return _BluetoothConnected!!
        }
        _BluetoothConnected = ImageVector.Builder(
            name = "BluetoothConnected",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(186.4f, 172.8f)
                lineTo(126.67f, 128f)
                lineTo(186.4f, 83.2f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.4f)
                lineToRelative(-64f, -48f)
                arcTo(4f, 4f, 0f, false, false, 116f, 32f)
                verticalLineToRelative(88f)
                lineTo(58.4f, 76.8f)
                arcToRelative(4f, 4f, 0f, false, false, -4.8f, 6.4f)
                lineTo(113.33f, 128f)
                lineTo(53.6f, 172.8f)
                arcToRelative(4f, 4f, 0f, false, false, 4.8f, 6.4f)
                lineTo(116f, 136f)
                verticalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 6.4f, 3.2f)
                lineToRelative(64f, -48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.4f)
                close()
                moveTo(124f, 40f)
                lineToRelative(53.33f, 40f)
                lineTo(124f, 120f)
                close()
                moveToRelative(0f, 176f)
                verticalLineTo(136f)
                lineToRelative(53.33f, 40f)
                close()
                moveTo(52f, 136f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 52f, 136f)
                close()
                moveToRelative(152f, -8f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 204f, 128f)
                close()
            }
        }.build()
        return _BluetoothConnected!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothConnected: ImageVector? = null
