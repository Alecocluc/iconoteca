package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BluetoothConnected: ImageVector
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
                moveTo(187.6f, 171.2f)
                lineTo(130f, 128f)
                lineToRelative(57.6f, -43.2f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -9.6f)
                lineToRelative(-64f, -48f)
                arcTo(6f, 6f, 0f, false, false, 114f, 32f)
                verticalLineToRelative(84f)
                lineTo(59.6f, 75.2f)
                arcToRelative(6f, 6f, 0f, false, false, -7.2f, 9.6f)
                lineTo(110f, 128f)
                lineTo(52.4f, 171.2f)
                arcToRelative(6f, 6f, 0f, false, false, 7.2f, 9.6f)
                lineTo(114f, 140f)
                verticalLineToRelative(84f)
                arcToRelative(6f, 6f, 0f, false, false, 9.6f, 4.8f)
                lineToRelative(64f, -48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -9.6f)
                close()
                moveTo(126f, 44f)
                lineToRelative(48f, 36f)
                lineToRelative(-48f, 36f)
                close()
                moveToRelative(0f, 168f)
                verticalLineTo(140f)
                lineToRelative(48f, 36f)
                close()
                moveTo(52f, 138f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 52f, 138f)
                close()
                moveToRelative(154f, -10f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 206f, 128f)
                close()
            }
        }.build()
        return _BluetoothConnected!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothConnected: ImageVector? = null
