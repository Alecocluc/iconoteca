package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BluetoothX: ImageVector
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
                moveTo(186.4f, 172.8f)
                lineTo(126.67f, 128f)
                lineToRelative(27.73f, -20.8f)
                arcToRelative(4f, 4f, 0f, true, false, -4.8f, -6.4f)
                lineTo(124f, 120f)
                verticalLineTo(40f)
                lineToRelative(25.6f, 19.2f)
                arcToRelative(4f, 4f, 0f, false, false, 4.8f, -6.4f)
                lineToRelative(-32f, -24f)
                arcTo(4f, 4f, 0f, false, false, 116f, 32f)
                verticalLineToRelative(88f)
                lineTo(58.4f, 76.8f)
                arcToRelative(4f, 4f, 0f, false, false, -4.8f, 6.4f)
                lineTo(113.33f, 128f)
                lineTo(53.6f, 172.8f)
                arcToRelative(4f, 4f, 0f, false, false, 4.8f, 6.4f)
                lineTo(116f, 136f)
                verticalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 2.21f, 3.58f)
                arcTo(4.05f, 4.05f, 0f, false, false, 120f, 228f)
                arcToRelative(4f, 4f, 0f, false, false, 2.4f, -0.8f)
                lineToRelative(64f, -48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.4f)
                close()
                moveTo(124f, 216f)
                verticalLineTo(136f)
                lineToRelative(53.33f, 40f)
                close()
                moveTo(234.83f, 101.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(208f, 85.66f)
                lineToRelative(-21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(202.34f, 80f)
                lineTo(181.17f, 58.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(208f, 74.34f)
                lineToRelative(21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                lineTo(213.66f, 80f)
                close()
            }
        }.build()
        return _BluetoothX!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothX: ImageVector? = null
