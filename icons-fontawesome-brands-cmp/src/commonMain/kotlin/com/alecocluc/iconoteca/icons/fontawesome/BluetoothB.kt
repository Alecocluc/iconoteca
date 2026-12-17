package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.BluetoothB: ImageVector
    get() {
        if (_BluetoothB != null) {
            return _BluetoothB!!
        }
        _BluetoothB = ImageVector.Builder(
            name = "BluetoothB",
            defaultWidth = 256.dp,
            defaultHeight = 512.dp,
            viewportWidth = 256f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164.9f, 260f)
                lineTo(257.5f, 156.7f)
                lineTo(111.6f, 0f)
                lineTo(111.6f, 206.3f)
                lineTo(25.4f, 120.2f)
                lineTo(-6f, 151.6f)
                lineTo(102.1f, 260f)
                lineTo(-6f, 368.4f)
                lineTo(25.4f, 399.8f)
                lineTo(111.6f, 313.7f)
                lineTo(114.3f, 512f)
                lineTo(262.8f, 363.4f)
                lineTo(164.9f, 260f)
                close()
                moveToRelative(40.9f, -103f)
                lineToRelative(-50f, 50f)
                lineToRelative(-0.3f, -100.3f)
                lineToRelative(50.3f, 50.3f)
                close()
                moveToRelative(-50f, 156f)
                lineToRelative(50f, 50f)
                lineToRelative(-50.3f, 50.3f)
                lineToRelative(0.3f, -100.3f)
                close()
            }
        }.build()
        return _BluetoothB!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothB: ImageVector? = null
