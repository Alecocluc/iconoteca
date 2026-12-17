package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BluetoothSearching: ImageVector
    get() {
        if (_BluetoothSearching != null) {
            return _BluetoothSearching!!
        }
        _BluetoothSearching = ImageVector.Builder(
            name = "BluetoothSearching",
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
                moveTo(11.41f, 12f)
                lineTo(15f, 8.42f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0f, -1.42f)
                lineToRelative(-4.29f, -4.29f)
                curveToRelative(-0.63f, -0.63f, -1.71f, -0.19f, -1.71f, 0.7f)
                verticalLineToRelative(6.18f)
                lineTo(5.11f, 5.7f)
                arcTo(0.996f, 0.996f, 0f, true, false, 3.7f, 7.11f)
                lineTo(8.59f, 12f)
                lineTo(3.7f, 16.89f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineTo(9f, 14.41f)
                verticalLineToRelative(6.18f)
                curveToRelative(0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f)
                lineTo(15f, 17f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0f, -1.42f)
                lineTo(11.41f, 12f)
                close()
                moveTo(11f, 5.83f)
                lineToRelative(1.88f, 1.88f)
                lineTo(11f, 9.59f)
                verticalLineTo(5.83f)
                close()
                moveToRelative(0f, 12.34f)
                verticalLineToRelative(-3.76f)
                lineToRelative(1.88f, 1.88f)
                lineTo(11f, 18.17f)
                close()
            }
        }.build()
        return _BluetoothSearching!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothSearching: ImageVector? = null
