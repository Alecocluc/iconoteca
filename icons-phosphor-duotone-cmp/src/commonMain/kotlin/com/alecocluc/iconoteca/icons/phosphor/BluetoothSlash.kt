package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BluetoothSlash: ImageVector
    get() {
        if (_BluetoothSlash != null) {
            return _BluetoothSlash!!
        }
        _BluetoothSlash = ImageVector.Builder(
            name = "BluetoothSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(120f, 128f)
                lineToRelative(64f, 48f)
                lineToRelative(-64f, 48f)
                close()
                moveToRelative(0f, -96f)
                verticalLineToRelative(96f)
                lineToRelative(64f, -48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.92f, 210.62f)
                lineToRelative(-160f, -176f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineToRelative(70.84f, 77.93f)
                lineTo(51.2f, 169.6f)
                arcToRelative(8f, 8f, 0f, true, false, 9.6f, 12.8f)
                lineTo(112f, 144f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 12.8f, 6.4f)
                lineToRelative(50.83f, -38.12f)
                lineToRelative(26.45f, 29.1f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(128f, 208f)
                verticalLineTo(144f)
                lineToRelative(11.73f, 8.8f)
                lineToRelative(25.08f, 27.59f)
                close()
                moveTo(112f, 71.63f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 12.8f, -6.4f)
                lineToRelative(64f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 12.8f)
                lineToRelative(-33.53f, 25.15f)
                arcToRelative(8f, 8f, 0f, false, true, -9.6f, -12.8f)
                lineToRelative(25f, -18.75f)
                lineTo(128f, 48f)
                verticalLineTo(71.63f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
            }
        }.build()
        return _BluetoothSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothSlash: ImageVector? = null
