package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BluetoothConnected24: ImageVector
    get() {
        if (_BluetoothConnected24 != null) {
            return _BluetoothConnected24!!
        }
        _BluetoothConnected24 = ImageVector.Builder(
            name = "BluetoothConnected24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.46f, 2.06f)
                curveToRelative(0.28f, -0.12f, 0.6f, -0.05f, 0.82f, 0.16f)
                lineToRelative(5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.04f, 1.1f)
                lineTo(12.9f, 12f)
                lineToRelative(4.33f, 3.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.04f, 1.1f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.28f, -0.53f)
                verticalLineToRelative(-7.63f)
                lineToRelative(-3.76f, 3.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, -1.14f)
                lineTo(10.6f, 12f)
                lineTo(6.26f, 8.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.14f)
                lineToRelative(3.76f, 3.2f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.3f, 0.18f, -0.58f, 0.46f, -0.7f)
                close()
                moveToRelative(1.04f, 11.56f)
                verticalLineToRelative(5.82f)
                lineToRelative(3.14f, -3.15f)
                lineToRelative(-3.14f, -2.67f)
                close()
                moveToRelative(0f, -3.24f)
                lineToRelative(3.14f, -2.67f)
                lineToRelative(-3.14f, -3.15f)
                verticalLineToRelative(5.82f)
                close()
                moveTo(20f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(5f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _BluetoothConnected24!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothConnected24: ImageVector? = null
