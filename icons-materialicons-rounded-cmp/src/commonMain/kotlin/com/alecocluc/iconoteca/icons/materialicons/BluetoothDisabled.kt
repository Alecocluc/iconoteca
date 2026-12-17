package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BluetoothDisabled: ImageVector
    get() {
        if (_BluetoothDisabled != null) {
            return _BluetoothDisabled!!
        }
        _BluetoothDisabled = ImageVector.Builder(
            name = "BluetoothDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.29f, 17.89f)
                lineTo(6.11f, 4.7f)
                arcTo(0.996f, 0.996f, 0f, true, false, 4.7f, 6.11f)
                lineTo(10.59f, 12f)
                lineTo(5.7f, 16.89f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineTo(11f, 14.41f)
                verticalLineToRelative(6.18f)
                curveToRelative(0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f)
                lineToRelative(3.59f, -3.59f)
                lineToRelative(1.59f, 1.59f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.38f, -0.39f, 0.38f, -1.03f, -0.01f, -1.41f)
                close()
                moveToRelative(-6.29f, 0.28f)
                verticalLineToRelative(-3.76f)
                lineToRelative(1.88f, 1.88f)
                lineTo(13f, 18.17f)
                close()
                moveToRelative(0f, -12.34f)
                lineToRelative(1.88f, 1.88f)
                lineToRelative(-1.47f, 1.47f)
                lineToRelative(1.41f, 1.41f)
                lineTo(17f, 8.42f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0f, -1.42f)
                lineToRelative(-4.29f, -4.29f)
                curveToRelative(-0.63f, -0.63f, -1.71f, -0.19f, -1.71f, 0.7f)
                verticalLineToRelative(3.36f)
                lineToRelative(2f, 2f)
                verticalLineTo(5.83f)
                close()
            }
        }.build()
        return _BluetoothDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothDisabled: ImageVector? = null
