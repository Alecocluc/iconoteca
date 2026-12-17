package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BluetoothSearching24: ImageVector
    get() {
        if (_BluetoothSearching24 != null) {
            return _BluetoothSearching24!!
        }
        _BluetoothSearching24 = ImageVector.Builder(
            name = "BluetoothSearching24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.62f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, true, 1.09f, 0.21f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.09f, 1.5f)
                lineTo(13.6f, 12f)
                lineToRelative(4.02f, 3.22f)
                arcToRelative(1f, 1f, 0f, false, true, 0.09f, 1.49f)
                lineToRelative(-5f, 5f)
                arcTo(1f, 1f, 0f, false, true, 11f, 21f)
                verticalLineToRelative(-6.92f)
                lineToRelative(-3.38f, 2.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.24f, -1.56f)
                lineTo(10.4f, 12f)
                lineTo(6.38f, 8.78f)
                arcToRelative(1f, 1f, 0f, false, true, 1.24f, -1.56f)
                lineTo(11f, 9.92f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.62f, -0.92f)
                close()
                moveToRelative(1.38f, 12f)
                verticalLineToRelative(4.5f)
                lineToRelative(2.5f, -2.5f)
                lineToRelative(-2.5f, -2f)
                close()
                moveToRelative(0f, -4.16f)
                lineToRelative(2.5f, -2f)
                lineToRelative(-2.5f, -2.5f)
                verticalLineToRelative(4.5f)
                close()
                moveToRelative(5.5f, -0.79f)
                arcToRelative(1f, 1f, 0f, false, true, 1.37f, 0.37f)
                curveToRelative(0.44f, 0.76f, 0.63f, 1.63f, 0.63f, 2.5f)
                curveToRelative(0f, 0.87f, -0.2f, 1.74f, -0.63f, 2.5f)
                arcToRelative(1f, 1f, 0f, true, true, -1.74f, -1f)
                curveToRelative(0.24f, -0.41f, 0.37f, -0.92f, 0.37f, -1.5f)
                reflectiveCurveToRelative(-0.13f, -1.09f, -0.37f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.37f, -1.37f)
                close()
                moveToRelative(3.29f, -2.08f)
                arcToRelative(1f, 1f, 0f, false, false, -1.58f, 1.24f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, 0f, 7.42f)
                arcToRelative(1f, 1f, 0f, false, false, 1.58f, 1.24f)
                arcToRelative(7.97f, 7.97f, 0f, false, false, 0f, -9.9f)
                close()
            }
        }.build()
        return _BluetoothSearching24!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothSearching24: ImageVector? = null
