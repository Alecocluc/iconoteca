package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BluetoothDisabled24: ImageVector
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
                moveToRelative(16.68f, 17.74f)
                lineToRelative(4.04f, 4.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(8.48f, 8.48f)
                lineToRelative(-4.32f, 3.46f)
                arcToRelative(1f, 1f, 0f, true, false, 1.24f, 1.56f)
                lineToRelative(3.38f, -2.7f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 1.7f, 0.7f)
                lineToRelative(3.98f, -3.96f)
                close()
                moveToRelative(-3.58f, -3.58f)
                lineToRelative(2.16f, 2.16f)
                lineTo(13f, 18.6f)
                verticalLineToRelative(-4.5f)
                lineToRelative(0.1f, 0.07f)
                close()
                moveToRelative(4.52f, -5.38f)
                lineToRelative(-3.14f, 2.52f)
                lineToRelative(-1.42f, -1.43f)
                lineToRelative(2.44f, -1.95f)
                lineToRelative(-2.5f, -2.5f)
                verticalLineToRelative(4.4f)
                lineToRelative(-2f, -2f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.7f, -0.7f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, 1.48f)
                close()
            }
        }.build()
        return _BluetoothDisabled24!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothDisabled24: ImageVector? = null
