package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BluetoothSearching20: ImageVector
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
                moveTo(10.28f, 2.22f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9f, 2.75f)
                verticalLineToRelative(5.67f)
                lineTo(6.22f, 6.17f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.94f, 1.16f)
                lineTo(8.56f, 10f)
                lineToRelative(-3.28f, 2.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.94f, 1.16f)
                lineTo(9f, 11.58f)
                verticalLineToRelative(5.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.28f, 0.53f)
                lineToRelative(4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.06f, -1.11f)
                lineTo(10.94f, 10f)
                lineToRelative(3.28f, -2.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.06f, -1.11f)
                lineToRelative(-4f, -4f)
                close()
                moveToRelative(0.22f, 13.22f)
                verticalLineToRelative(-3.86f)
                lineToRelative(2.13f, 1.73f)
                lineToRelative(-2.13f, 2.13f)
                close()
                moveToRelative(2.13f, -8.75f)
                lineTo(10.5f, 8.42f)
                verticalLineTo(4.56f)
                lineToRelative(2.13f, 2.13f)
                close()
                moveToRelative(5.62f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.35f, 0.64f)
                arcToRelative(6.22f, 6.22f, 0f, false, true, 0f, 5.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.35f, 0.64f)
                arcToRelative(7.72f, 7.72f, 0f, false, false, 0f, -6.64f)
                close()
                moveToRelative(-3f, 1.13f)
                curveToRelative(0.4f, -0.14f, 0.82f, 0.07f, 0.96f, 0.46f)
                arcToRelative(5.24f, 5.24f, 0f, false, true, 0f, 3.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.42f, -0.5f)
                arcToRelative(3.74f, 3.74f, 0f, false, false, 0f, -2.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.46f, -0.95f)
                close()
            }
        }.build()
        return _BluetoothSearching20!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothSearching20: ImageVector? = null
