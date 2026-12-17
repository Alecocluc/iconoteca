package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BluetoothSlash: ImageVector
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
                moveTo(211f, 213.31f)
                lineTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineToRelative(74f, 81.42f)
                lineToRelative(-0.14f, 0f)
                arcToRelative(5.17f, 5.17f, 0f, false, false, -0.51f, 0.18f)
                lineToRelative(-0.15f, 0.06f)
                lineToRelative(-0.05f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -0.56f, 0.35f)
                lineToRelative(-0.05f, 0f)
                lineToRelative(-64f, 48f)
                arcToRelative(4f, 4f, 0f, false, false, 4.8f, 6.4f)
                lineTo(116f, 136f)
                verticalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 2.21f, 3.58f)
                arcTo(4.05f, 4.05f, 0f, false, false, 120f, 228f)
                arcToRelative(4f, 4f, 0f, false, false, 2.4f, -0.8f)
                lineToRelative(53.74f, -40.3f)
                lineTo(205f, 218.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveTo(124f, 216f)
                verticalLineTo(136f)
                lineToRelative(18.44f, 13.83f)
                lineTo(170.73f, 181f)
                close()
                moveTo(116f, 71.63f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 6.4f, -3.2f)
                lineToRelative(64f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 6.4f)
                lineToRelative(-33.53f, 25.15f)
                arcToRelative(4f, 4f, 0f, false, true, -2.4f, 0.8f)
                arcToRelative(4f, 4f, 0f, false, true, -2.4f, -7.2f)
                lineToRelative(29.26f, -22f)
                lineTo(124f, 40f)
                verticalLineTo(71.63f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
            }
        }.build()
        return _BluetoothSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothSlash: ImageVector? = null
