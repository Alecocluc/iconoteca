package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BluetoothX: ImageVector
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
                moveTo(187.6f, 171.2f)
                lineTo(130f, 128f)
                lineToRelative(25.6f, -19.2f)
                arcToRelative(6f, 6f, 0f, true, false, -7.2f, -9.6f)
                lineTo(126f, 116f)
                verticalLineTo(44f)
                lineToRelative(22.4f, 16.8f)
                arcToRelative(6f, 6f, 0f, true, false, 7.2f, -9.6f)
                lineToRelative(-32f, -24f)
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
                moveTo(126f, 212f)
                verticalLineTo(140f)
                lineToRelative(48f, 36f)
                close()
                moveTo(236.24f, 99.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(208f, 88.49f)
                lineToRelative(-19.76f, 19.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(199.51f, 80f)
                lineTo(179.76f, 60.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(208f, 71.51f)
                lineToRelative(19.76f, -19.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(216.49f, 80f)
                close()
            }
        }.build()
        return _BluetoothX!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothX: ImageVector? = null
