package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BatteryAndroidFrameShare: ImageVector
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
                moveTo(40f, 720f)
                lineTo(40f, 240f)
                lineTo(772f, 240f)
                lineTo(711f, 300f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                lineTo(470f, 660f)
                lineTo(470f, 720f)
                lineTo(40f, 720f)
                close()
                moveTo(530f, 630f)
                lineTo(530f, 450f)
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
                lineTo(470f, 390f)
                lineTo(470f, 630f)
                close()
            }
        }.build()
        return _BatteryAndroidFrameShare!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidFrameShare: ImageVector? = null
