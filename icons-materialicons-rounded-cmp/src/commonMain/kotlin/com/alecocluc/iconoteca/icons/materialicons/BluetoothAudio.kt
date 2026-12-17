package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BluetoothAudio: ImageVector
    get() {
        if (_BluetoothAudio != null) {
            return _BluetoothAudio!!
        }
        _BluetoothAudio = ImageVector.Builder(
            name = "BluetoothAudio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.98f, 10.28f)
                lineToRelative(-1.38f, 1.38f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.51f, 0f, 0.71f)
                lineToRelative(1.38f, 1.38f)
                curveToRelative(0.28f, 0.28f, 0.75f, 0.15f, 0.85f, -0.23f)
                curveToRelative(0.11f, -0.5f, 0.17f, -1f, 0.17f, -1.52f)
                arcToRelative(6f, 6f, 0f, false, false, -0.18f, -1.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.84f, -0.24f)
                close()
                moveToRelative(4.12f, -2.5f)
                arcToRelative(0.863f, 0.863f, 0f, false, false, -1.4f, -0.24f)
                curveToRelative(-0.26f, 0.26f, -0.31f, 0.64f, -0.17f, 0.98f)
                curveToRelative(0.46f, 1.07f, 0.72f, 2.24f, 0.72f, 3.47f)
                curveToRelative(0f, 1.24f, -0.26f, 2.42f, -0.73f, 3.49f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, 0.16f, 0.94f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, 1.35f, -0.23f)
                curveToRelative(0.63f, -1.3f, 0.98f, -2.76f, 0.98f, -4.3f)
                arcToRelative(9.995f, 9.995f, 0f, false, false, -0.91f, -4.11f)
                close()
                moveTo(11.39f, 12f)
                lineToRelative(3.59f, -3.58f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0f, -1.42f)
                lineToRelative(-4.29f, -4.29f)
                curveToRelative(-0.63f, -0.63f, -1.71f, -0.18f, -1.71f, 0.71f)
                verticalLineTo(9.6f)
                lineTo(5.09f, 5.7f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineTo(8.57f, 12f)
                lineToRelative(-4.89f, 4.89f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(3.89f, -3.89f)
                verticalLineToRelative(6.18f)
                curveToRelative(0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f)
                lineToRelative(4.3f, -4.3f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0f, -1.42f)
                lineTo(11.39f, 12f)
                close()
                moveToRelative(-0.41f, -6.17f)
                lineToRelative(1.88f, 1.88f)
                lineToRelative(-1.88f, 1.88f)
                verticalLineTo(5.83f)
                close()
                moveToRelative(0f, 12.34f)
                verticalLineToRelative(-3.76f)
                lineToRelative(1.88f, 1.88f)
                lineToRelative(-1.88f, 1.88f)
                close()
            }
        }.build()
        return _BluetoothAudio!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothAudio: ImageVector? = null
