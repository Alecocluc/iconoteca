package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BluetoothDisabled24: ImageVector
    get() {
        if (_BluetoothDisabled24 != null) {
            return _BluetoothDisabled24!!
        }
        _BluetoothDisabled24 = ImageVector.Builder(
            name = "BluetoothDisabled24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.5f, 17.56f)
                lineToRelative(4.22f, 4.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(8.56f, 8.56f)
                lineToRelative(-4.52f, 3.84f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.98f, 1.14f)
                lineToRelative(3.76f, -3.2f)
                verticalLineToRelative(7.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.28f, 0.53f)
                lineToRelative(4.22f, -4.22f)
                close()
                moveToRelative(-3.6f, -3.6f)
                lineToRelative(2.54f, 2.54f)
                lineToRelative(-2.94f, 2.94f)
                verticalLineToRelative(-5.82f)
                lineToRelative(0.4f, 0.35f)
                close()
                moveToRelative(4.34f, -5.64f)
                lineToRelative(-3.1f, 2.64f)
                lineToRelative(-1.07f, -1.07f)
                lineToRelative(2.57f, -2.18f)
                lineToRelative(-3.14f, -3.15f)
                verticalLineToRelative(4.76f)
                lineTo(11f, 7.82f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.28f, -0.53f)
                lineToRelative(5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.04f, 1.1f)
                close()
            }
        }.build()
        return _BluetoothDisabled24!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothDisabled24: ImageVector? = null
