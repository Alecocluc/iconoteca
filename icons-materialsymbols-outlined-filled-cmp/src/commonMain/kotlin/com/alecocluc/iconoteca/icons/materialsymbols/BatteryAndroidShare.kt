package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryAndroidShare: ImageVector
    get() {
        if (_BatteryAndroidShare != null) {
            return _BatteryAndroidShare!!
        }
        _BatteryAndroidShare = ImageVector.Builder(
            name = "BatteryAndroidShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 720f)
                quadTo(92f, 720f, 66f, 694f)
                quadTo(40f, 668f, 40f, 630f)
                lineTo(40f, 330f)
                quadTo(40f, 292f, 66f, 266f)
                quadTo(92f, 240f, 130f, 240f)
                lineTo(772f, 240f)
                lineTo(619f, 390f)
                lineTo(590f, 390f)
                quadTo(542f, 390f, 506f, 426f)
                quadTo(470f, 462f, 470f, 510f)
                lineTo(470f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(760f, 626f)
                lineTo(717f, 583f)
                lineTo(791f, 510f)
                lineTo(590f, 510f)
                lineTo(590f, 630f)
                lineTo(530f, 630f)
                lineTo(530f, 510f)
                quadTo(530f, 486f, 548f, 468f)
                quadTo(566f, 450f, 590f, 450f)
                lineTo(791f, 450f)
                lineTo(718f, 376f)
                lineTo(760f, 334f)
                lineTo(906f, 480f)
                lineTo(760f, 626f)
                close()
            }
        }.build()
        return _BatteryAndroidShare!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidShare: ImageVector? = null
