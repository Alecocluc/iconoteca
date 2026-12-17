package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BluetoothSlash: ImageVector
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
                moveTo(212.44f, 212f)
                lineTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineToRelative(72.32f, 79.55f)
                lineTo(52.4f, 171.2f)
                arcToRelative(6f, 6f, 0f, false, false, 7.2f, 9.6f)
                lineTo(114f, 140f)
                verticalLineToRelative(84f)
                arcToRelative(6f, 6f, 0f, false, false, 9.6f, 4.8f)
                lineToRelative(52.28f, -39.21f)
                lineTo(203.56f, 220f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveTo(126f, 212f)
                verticalLineTo(140f)
                lineToRelative(15.09f, 11.31f)
                lineToRelative(26.68f, 29.36f)
                close()
                moveTo(114f, 71.63f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 9.6f, -4.8f)
                lineToRelative(64f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 9.6f)
                lineTo(154.07f, 110f)
                arcToRelative(6f, 6f, 0f, false, true, -7.2f, -9.6f)
                lineTo(174f, 80f)
                lineTo(126f, 44f)
                verticalLineTo(71.63f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
            }
        }.build()
        return _BluetoothSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothSlash: ImageVector? = null
