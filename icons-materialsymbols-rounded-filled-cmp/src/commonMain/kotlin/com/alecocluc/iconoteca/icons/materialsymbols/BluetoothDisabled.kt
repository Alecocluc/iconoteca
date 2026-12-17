package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BluetoothDisabled: ImageVector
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
                moveTo(450f, 552f)
                lineTo(277f, 725f)
                quadTo(268f, 734f, 256f, 734f)
                quadTo(244f, 734f, 235f, 725f)
                quadTo(226f, 716f, 226f, 704f)
                quadTo(226f, 692f, 235f, 683f)
                lineTo(410f, 508f)
                lineTo(77f, 175f)
                quadTo(68f, 166f, 68f, 154f)
                quadTo(68f, 142f, 77f, 133f)
                quadTo(86f, 124f, 98f, 124f)
                quadTo(110f, 124f, 119f, 133f)
                lineTo(827f, 841f)
                quadTo(836f, 850f, 836f, 862f)
                quadTo(836f, 874f, 827f, 883f)
                quadTo(818f, 892f, 806f, 892f)
                quadTo(794f, 892f, 785f, 883f)
                lineTo(624f, 722f)
                lineTo(501f, 845f)
                quadTo(496f, 850f, 490.5f, 852f)
                quadTo(485f, 854f, 480f, 854f)
                quadTo(469f, 854f, 459.5f, 846f)
                quadTo(450f, 838f, 450f, 824f)
                lineTo(450f, 552f)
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
                lineTo(450f, 136f)
                quadTo(450f, 122f, 459.5f, 114f)
                quadTo(469f, 106f, 480f, 106f)
                quadTo(485f, 106f, 490.5f, 108f)
                quadTo(496f, 110f, 501f, 115f)
                lineTo(673f, 287f)
                quadTo(678f, 292f, 680f, 297f)
                quadTo(682f, 302f, 682f, 308f)
                quadTo(682f, 314f, 680f, 319f)
                quadTo(678f, 324f, 673f, 329f)
                lineTo(536f, 466f)
                close()
            }
        }.build()
        return _BluetoothDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothDisabled: ImageVector? = null
