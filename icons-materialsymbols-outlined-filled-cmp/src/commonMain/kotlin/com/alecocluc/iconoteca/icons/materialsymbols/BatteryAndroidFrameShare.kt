package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryAndroidFrameShare: ImageVector
    get() {
        if (_BatteryAndroidFrameShare != null) {
            return _BatteryAndroidFrameShare!!
        }
        _BatteryAndroidFrameShare = ImageVector.Builder(
            name = "BatteryAndroidFrameShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 720f)
                quadTo(92.5f, 720f, 66.25f, 693.75f)
                quadTo(40f, 667.5f, 40f, 630f)
                lineTo(40f, 330f)
                quadTo(40f, 292.5f, 66.25f, 266.25f)
                quadTo(92.5f, 240f, 130f, 240f)
                lineTo(772f, 240f)
                lineTo(711f, 300f)
                lineTo(130f, 300f)
                quadTo(117.25f, 300f, 108.63f, 308.62f)
                quadTo(100f, 317.25f, 100f, 330f)
                lineTo(100f, 630f)
                quadTo(100f, 642.75f, 108.63f, 651.37f)
                quadTo(117.25f, 660f, 130f, 660f)
                lineTo(470f, 660f)
                lineTo(470f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(530f, 630f)
                lineTo(530f, 510f)
                quadTo(530f, 486f, 548f, 468f)
                quadTo(566f, 450f, 590f, 450f)
                lineTo(791f, 450f)
                lineTo(718f, 376f)
                lineTo(760f, 334f)
                lineTo(906f, 480f)
                lineTo(760f, 626f)
                lineTo(717f, 583f)
                lineTo(791f, 510f)
                lineTo(590f, 510f)
                lineTo(590f, 630f)
                lineTo(530f, 630f)
                close()
                moveTo(470f, 630f)
                lineTo(130f, 630f)
                lineTo(130f, 330f)
                lineTo(680f, 330f)
                lineTo(619f, 390f)
                lineTo(590f, 390f)
                quadTo(542f, 390f, 506f, 426f)
                quadTo(470f, 462f, 470f, 510f)
                lineTo(470f, 630f)
                close()
            }
        }.build()
        return _BatteryAndroidFrameShare!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidFrameShare: ImageVector? = null
