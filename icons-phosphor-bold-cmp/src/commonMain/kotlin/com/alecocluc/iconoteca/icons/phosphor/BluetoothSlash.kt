package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BluetoothSlash: ImageVector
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
            ) {
                moveTo(216.88f, 207.93f)
                lineToRelative(-160f, -176f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineTo(107f, 122.75f)
                lineTo(48.8f, 166.4f)
                arcToRelative(12f, 12f, 0f, true, false, 14.4f, 19.2f)
                lineTo(108f, 152f)
                verticalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 19.2f, 9.6f)
                lineToRelative(47.91f, -35.94f)
                lineToRelative(24f, 26.41f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveTo(132f, 200f)
                verticalLineTo(152f)
                lineToRelative(5f, 3.77f)
                lineToRelative(21.87f, 24.06f)
                close()
                moveTo(108f, 59.74f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 19.2f, -9.6f)
                lineToRelative(64f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 19.2f)
                lineToRelative(-27.1f, 20.33f)
                arcToRelative(12f, 12f, 0f, false, true, -14.4f, -19.2f)
                lineTo(164f, 80f)
                lineTo(132f, 56f)
                verticalLineToRelative(3.74f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _BluetoothSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothSlash: ImageVector? = null
