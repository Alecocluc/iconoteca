package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BluetoothConnected: ImageVector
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
                moveTo(191.2f, 166.4f)
                lineTo(140f, 128f)
                lineToRelative(51.2f, -38.4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -19.2f)
                lineToRelative(-64f, -48f)
                arcTo(12f, 12f, 0f, false, false, 108f, 32f)
                verticalLineToRelative(72f)
                lineTo(63.2f, 70.4f)
                arcTo(12f, 12f, 0f, false, false, 48.8f, 89.6f)
                lineTo(100f, 128f)
                lineTo(48.8f, 166.4f)
                arcToRelative(12f, 12f, 0f, true, false, 14.4f, 19.2f)
                lineTo(108f, 152f)
                verticalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 19.2f, 9.6f)
                lineToRelative(64f, -48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -19.2f)
                close()
                moveTo(132f, 56f)
                lineToRelative(32f, 24f)
                lineToRelative(-32f, 24f)
                close()
                moveToRelative(0f, 144f)
                verticalLineTo(152f)
                lineToRelative(32f, 24f)
                close()
                moveTo(48f, 144f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 48f, 144f)
                close()
                moveToRelative(168f, -16f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 216f, 128f)
                close()
            }
        }.build()
        return _BluetoothConnected!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothConnected: ImageVector? = null
