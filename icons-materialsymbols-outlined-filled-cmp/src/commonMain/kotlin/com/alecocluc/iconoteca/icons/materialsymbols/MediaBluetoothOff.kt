package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MediaBluetoothOff: ImageVector
    get() {
        if (_MediaBluetoothOff != null) {
            return _MediaBluetoothOff!!
        }
        _MediaBluetoothOff = ImageVector.Builder(
            name = "MediaBluetoothOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(819f, 901f)
                lineTo(620f, 703f)
                lineTo(561f, 764f)
                lineTo(530f, 733f)
                lineTo(589f, 672f)
                lineTo(420f, 503f)
                lineTo(420f, 690f)
                quadTo(420f, 753f, 376.5f, 796.5f)
                quadTo(333f, 840f, 270f, 840f)
                quadTo(207f, 840f, 163.5f, 796.5f)
                quadTo(120f, 753f, 120f, 690f)
                quadTo(120f, 627f, 163.5f, 583.5f)
                quadTo(207f, 540f, 270f, 540f)
                quadTo(296f, 540f, 320f, 548f)
                quadTo(344f, 556f, 360f, 570f)
                lineTo(360f, 443f)
                lineTo(69f, 153f)
                lineTo(112f, 110f)
                lineTo(861f, 859f)
                lineTo(819f, 901f)
                close()
                moveTo(814f, 728f)
                lineTo(535f, 448f)
                lineTo(561f, 422f)
                lineTo(680f, 541f)
                lineTo(680f, 345f)
                lineTo(701f, 345f)
                lineTo(841f, 485f)
                lineTo(733f, 593f)
                lineTo(841f, 701f)
                lineTo(814f, 728f)
                close()
                moveTo(720f, 550f)
                lineTo(785f, 485f)
                lineTo(720f, 420f)
                lineTo(720f, 550f)
                close()
                moveTo(420f, 334f)
                lineTo(360f, 274f)
                lineTo(360f, 120f)
                lineTo(594f, 120f)
                lineTo(594f, 255f)
                lineTo(420f, 255f)
                lineTo(420f, 334f)
                close()
            }
        }.build()
        return _MediaBluetoothOff!!
    }

@Suppress("ObjectPropertyName")
private var _MediaBluetoothOff: ImageVector? = null
