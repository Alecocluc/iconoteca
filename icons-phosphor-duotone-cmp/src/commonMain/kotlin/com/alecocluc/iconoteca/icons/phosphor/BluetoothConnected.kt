package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BluetoothConnected: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 80f)
                lineToRelative(-64f, 48f)
                verticalLineTo(32f)
                close()
                moveTo(120f, 224f)
                lineToRelative(64f, -48f)
                lineToRelative(-64f, -48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188.8f, 169.6f)
                lineTo(133.33f, 128f)
                lineTo(188.8f, 86.4f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -12.8f)
                lineToRelative(-64f, -48f)
                arcTo(8f, 8f, 0f, false, false, 112f, 32f)
                verticalLineToRelative(80f)
                lineTo(60.8f, 73.6f)
                arcToRelative(8f, 8f, 0f, false, false, -9.6f, 12.8f)
                lineTo(106.67f, 128f)
                lineTo(51.2f, 169.6f)
                arcToRelative(8f, 8f, 0f, true, false, 9.6f, 12.8f)
                lineTo(112f, 144f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 12.8f, 6.4f)
                lineToRelative(64f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -12.8f)
                close()
                moveTo(128f, 48f)
                lineToRelative(42.67f, 32f)
                lineTo(128f, 112f)
                close()
                moveToRelative(0f, 160f)
                verticalLineTo(144f)
                lineToRelative(42.67f, 32f)
                close()
                moveTo(52f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 52f, 140f)
                close()
                moveToRelative(156f, -12f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 208f, 128f)
                close()
            }
        }.build()
        return _BluetoothConnected!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothConnected: ImageVector? = null
