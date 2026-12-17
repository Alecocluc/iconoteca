package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BluetoothDisabled20: ImageVector
    get() {
        if (_BluetoothDisabled20 != null) {
            return _BluetoothDisabled20!!
        }
        _BluetoothDisabled20 = ImageVector.Builder(
            name = "BluetoothDisabled20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.68f, 14.38f)
                lineToRelative(3.47f, 3.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(6.81f, 6.82f)
                lineToRelative(-3.68f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.94f, 1.16f)
                lineTo(9f, 11.58f)
                verticalLineToRelative(5.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.28f, 0.53f)
                lineToRelative(3.4f, -3.4f)
                close()
                moveToRelative(-1.21f, -1.2f)
                lineToRelative(0.15f, 0.14f)
                lineToRelative(-2.12f, 2.12f)
                verticalLineToRelative(-3.86f)
                lineToRelative(1.97f, 1.6f)
                close()
                moveToRelative(1.75f, -5.85f)
                lineTo(11.6f, 9.47f)
                lineTo(10.53f, 8.4f)
                lineToRelative(2.1f, -1.7f)
                lineToRelative(-2.13f, -2.14f)
                verticalLineToRelative(3.82f)
                lineTo(9f, 6.88f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.28f, -0.53f)
                lineToRelative(4f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.06f, 1.11f)
                close()
            }
        }.build()
        return _BluetoothDisabled20!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothDisabled20: ImageVector? = null
