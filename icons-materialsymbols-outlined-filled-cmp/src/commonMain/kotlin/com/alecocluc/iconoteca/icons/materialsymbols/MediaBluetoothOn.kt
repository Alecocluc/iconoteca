package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MediaBluetoothOn: ImageVector
    get() {
        if (_MediaBluetoothOn != null) {
            return _MediaBluetoothOn!!
        }
        _MediaBluetoothOn = ImageVector.Builder(
            name = "MediaBluetoothOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(163.5f, 796.5f)
                quadTo(120f, 753f, 120f, 690f)
                quadTo(120f, 627f, 163.5f, 583.5f)
                quadTo(207f, 540f, 270f, 540f)
                quadTo(296f, 540f, 319.5f, 547.5f)
                quadTo(343f, 555f, 360f, 570f)
                lineTo(360f, 120f)
                lineTo(594f, 120f)
                lineTo(594f, 255f)
                lineTo(420f, 255f)
                lineTo(420f, 690f)
                quadTo(420f, 753f, 376.5f, 796.5f)
                quadTo(333f, 840f, 270f, 840f)
                quadTo(207f, 840f, 163.5f, 796.5f)
                close()
                moveTo(681f, 840f)
                lineTo(681f, 644f)
                lineTo(561f, 764f)
                lineTo(530f, 733f)
                lineTo(670f, 593f)
                lineTo(530f, 453f)
                lineTo(561f, 422f)
                lineTo(680f, 541f)
                lineTo(680f, 345f)
                lineTo(701f, 345f)
                lineTo(841f, 485f)
                lineTo(733f, 593f)
                lineTo(841f, 701f)
                lineTo(702f, 840f)
                lineTo(681f, 840f)
                close()
                moveTo(721f, 766f)
                lineTo(786f, 701f)
                lineTo(721f, 636f)
                lineTo(721f, 766f)
                close()
                moveTo(720f, 550f)
                lineTo(785f, 485f)
                lineTo(720f, 420f)
                lineTo(720f, 550f)
                close()
            }
        }.build()
        return _MediaBluetoothOn!!
    }

@Suppress("ObjectPropertyName")
private var _MediaBluetoothOn: ImageVector? = null
