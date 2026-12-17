package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BluetoothX: ImageVector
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
                moveTo(192f, 176f)
                arcToRelative(8f, 8f, 0f, false, true, -3.2f, 6.4f)
                lineToRelative(-64f, 48f)
                arcTo(8f, 8f, 0f, false, true, 120f, 232f)
                arcToRelative(7.9f, 7.9f, 0f, false, true, -4.11f, -1.14f)
                arcToRelative(8.3f, 8.3f, 0f, false, true, -3.9f, -7.18f)
                verticalLineTo(144f)
                lineTo(60.76f, 182.4f)
                arcToRelative(8f, 8f, 0f, false, true, -11.16f, -1.55f)
                arcToRelative(8.26f, 8.26f, 0f, false, true, 1.8f, -11.43f)
                lineTo(106.66f, 128f)
                lineTo(51.38f, 86.57f)
                arcToRelative(8.19f, 8.19f, 0f, false, true, -2.13f, -10.93f)
                arcToRelative(8f, 8f, 0f, false, true, 11.51f, -2f)
                lineTo(112f, 112f)
                verticalLineTo(32.24f)
                arcToRelative(8.21f, 8.21f, 0f, false, true, 2.83f, -6.34f)
                arcToRelative(8f, 8f, 0f, false, true, 10f, -0.3f)
                lineToRelative(33.62f, 25.2f)
                arcTo(4f, 4f, 0f, false, true, 160f, 54f)
                verticalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, true, -1.6f, 3.2f)
                lineTo(133.34f, 128f)
                lineToRelative(55.5f, 41.6f)
                arcTo(8f, 8f, 0f, false, true, 192f, 176f)
                close()
                moveToRelative(45.47f, -77.87f)
                lineTo(219.37f, 80f)
                lineToRelative(18.11f, -18.11f)
                arcToRelative(8.21f, 8.21f, 0f, false, false, 0.41f, -11.37f)
                arcToRelative(8f, 8f, 0f, false, false, -11.49f, -0.18f)
                lineTo(208.05f, 68.69f)
                lineTo(189.93f, 50.58f)
                arcToRelative(8.23f, 8.23f, 0f, false, false, -11.38f, -0.41f)
                arcToRelative(8f, 8f, 0f, false, false, -0.18f, 11.49f)
                lineTo(196.73f, 80f)
                lineTo(178.58f, 98.13f)
                arcToRelative(8.2f, 8.2f, 0f, false, false, -0.6f, 11.1f)
                arcToRelative(8f, 8f, 0f, false, false, 11.71f, 0.43f)
                lineToRelative(18.36f, -18.35f)
                lineToRelative(18.35f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.72f, -0.43f)
                arcTo(8.21f, 8.21f, 0f, false, false, 237.51f, 98.13f)
                close()
            }
        }.build()
        return _BluetoothX!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothX: ImageVector? = null
