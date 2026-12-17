package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BluetoothConnected: ImageVector
    get() {
        if (_BluetoothConnected != null) {
            return _BluetoothConnected!!
        }
        _BluetoothConnected = ImageVector.Builder(
            name = "BluetoothConnected",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(451f, 866f)
                lineTo(451f, 552f)
                lineTo(257f, 746f)
                lineTo(215f, 704f)
                lineTo(439f, 480f)
                lineTo(215f, 256f)
                lineTo(257f, 214f)
                lineTo(451f, 408f)
                lineTo(451f, 94f)
                lineTo(481f, 94f)
                lineTo(695f, 308f)
                lineTo(523f, 480f)
                lineTo(695f, 652f)
                lineTo(481f, 866f)
                lineTo(451f, 866f)
                close()
                moveTo(511f, 408f)
                lineTo(611f, 308f)
                lineTo(511f, 210f)
                lineTo(511f, 408f)
                close()
                moveTo(511f, 750f)
                lineTo(611f, 652f)
                lineTo(511f, 552f)
                lineTo(511f, 750f)
                close()
                moveTo(165.5f, 514f)
                quadTo(151f, 500f, 151f, 480f)
                quadTo(151f, 460f, 165.5f, 445f)
                quadTo(180f, 430f, 200f, 430f)
                quadTo(220f, 430f, 234.5f, 445f)
                quadTo(249f, 460f, 249f, 480f)
                quadTo(249f, 500f, 234.5f, 514f)
                quadTo(220f, 528f, 200f, 528f)
                quadTo(180f, 528f, 165.5f, 514f)
                close()
                moveTo(725.5f, 514f)
                quadTo(711f, 500f, 711f, 480f)
                quadTo(711f, 460f, 725.5f, 445f)
                quadTo(740f, 430f, 760f, 430f)
                quadTo(780f, 430f, 794.5f, 445f)
                quadTo(809f, 460f, 809f, 480f)
                quadTo(809f, 500f, 794.5f, 514f)
                quadTo(780f, 528f, 760f, 528f)
                quadTo(740f, 528f, 725.5f, 514f)
                close()
            }
        }.build()
        return _BluetoothConnected!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothConnected: ImageVector? = null
