package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BluetoothConnected: ImageVector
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
                moveTo(192f, 176f)
                arcToRelative(8f, 8f, 0f, false, true, -3.2f, 6.4f)
                lineToRelative(-64f, 48f)
                arcTo(8f, 8f, 0f, false, true, 120f, 232f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(144f)
                lineTo(60.8f, 182.4f)
                arcToRelative(8f, 8f, 0f, false, true, -9.6f, -12.8f)
                lineTo(106.67f, 128f)
                lineTo(51.2f, 86.4f)
                arcToRelative(8f, 8f, 0f, false, true, 9.6f, -12.8f)
                lineTo(112f, 112f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 12.8f, -6.4f)
                lineToRelative(64f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 12.8f)
                lineTo(133.33f, 128f)
                lineToRelative(55.47f, 41.6f)
                arcTo(8f, 8f, 0f, false, true, 192f, 176f)
                close()
                moveTo(64f, 128f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 64f, 128f)
                close()
                moveToRelative(132f, -12f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 196f, 116f)
                close()
            }
        }.build()
        return _BluetoothConnected!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothConnected: ImageVector? = null
