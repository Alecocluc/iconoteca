package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BluetoothSearching20: ImageVector
    get() {
        if (_BluetoothSearching20 != null) {
            return _BluetoothSearching20!!
        }
        _BluetoothSearching20 = ImageVector.Builder(
            name = "BluetoothSearching20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.85f, 2.15f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 2.5f)
                verticalLineToRelative(6.4f)
                lineTo(5.83f, 6.12f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.66f, 0.76f)
                lineTo(8.74f, 10f)
                lineToRelative(-3.57f, 3.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.66f, 0.76f)
                lineTo(9f, 11.1f)
                verticalLineToRelative(6.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.02f, -0.73f)
                lineTo(10.26f, 10f)
                lineToRelative(3.57f, -3.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.02f, -0.73f)
                lineToRelative(-4f, -4f)
                close()
                moveTo(10f, 16.29f)
                verticalLineTo(11.1f)
                lineToRelative(2.77f, 2.42f)
                lineTo(10f, 16.3f)
                close()
                moveToRelative(2.77f, -9.81f)
                lineTo(10f, 8.9f)
                verticalLineTo(3.7f)
                lineToRelative(2.77f, 2.78f)
                close()
                moveToRelative(4.26f, 0.25f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.84f, 0.55f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 5.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.84f, 0.54f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -6.54f)
                close()
                moveToRelative(-2.29f, 1.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.69f, 0.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 4.13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.86f, -0.51f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.17f, -0.69f)
                close()
            }
        }.build()
        return _BluetoothSearching20!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothSearching20: ImageVector? = null
