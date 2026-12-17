package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BluetoothX: ImageVector
    get() {
        if (_BluetoothX != null) {
            return _BluetoothX!!
        }
        _BluetoothX = ImageVector.Builder(
            name = "BluetoothX",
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
                lineToRelative(11.61f, -8.71f)
                arcToRelative(12f, 12f, 0f, true, false, -14.4f, -19.2f)
                lineTo(132f, 104f)
                verticalLineTo(56f)
                lineToRelative(5.21f, 3.91f)
                arcToRelative(12f, 12f, 0f, true, false, 14.4f, -19.2f)
                lineTo(127.2f, 22.4f)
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
                moveTo(132f, 200f)
                verticalLineTo(152f)
                lineToRelative(32f, 24f)
                close()
                moveTo(240.49f, 95.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(208f, 97f)
                lineToRelative(-15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, -17f)
                lineTo(191f, 80f)
                lineTo(175.52f, 64.49f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(208f, 63f)
                lineToRelative(15.51f, -15.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(225f, 80f)
                close()
            }
        }.build()
        return _BluetoothX!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothX: ImageVector? = null
