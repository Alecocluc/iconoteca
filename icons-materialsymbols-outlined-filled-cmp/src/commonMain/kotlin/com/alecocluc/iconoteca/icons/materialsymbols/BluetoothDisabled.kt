package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BluetoothDisabled: ImageVector
    get() {
        if (_BluetoothDisabled != null) {
            return _BluetoothDisabled!!
        }
        _BluetoothDisabled = ImageVector.Builder(
            name = "BluetoothDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(806f, 904f)
                lineTo(624f, 722f)
                lineTo(480f, 866f)
                lineTo(450f, 866f)
                lineTo(450f, 552f)
                lineTo(256f, 746f)
                lineTo(214f, 704f)
                lineTo(410f, 508f)
                lineTo(56f, 154f)
                lineTo(98f, 112f)
                lineTo(848f, 862f)
                lineTo(806f, 904f)
                close()
                moveTo(510f, 750f)
                lineTo(580f, 680f)
                lineTo(510f, 610f)
                lineTo(510f, 750f)
                close()
                moveTo(536f, 466f)
                lineTo(494f, 423f)
                lineTo(610f, 308f)
                lineTo(510f, 210f)
                lineTo(510f, 439f)
                lineTo(450f, 379f)
                lineTo(450f, 94f)
                lineTo(480f, 94f)
                lineTo(694f, 308f)
                lineTo(536f, 466f)
                close()
            }
        }.build()
        return _BluetoothDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothDisabled: ImageVector? = null
