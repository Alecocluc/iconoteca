package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BatteryAndroidShare: ImageVector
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
                lineTo(699f, 240f)
                quadTo(719f, 240f, 726.5f, 258.5f)
                quadTo(734f, 277f, 720f, 291f)
                lineTo(619f, 390f)
                lineTo(590f, 390f)
                quadTo(542f, 390f, 506f, 426f)
                quadTo(470f, 462f, 470f, 510f)
                lineTo(470f, 690f)
                quadTo(470f, 703f, 461.5f, 711.5f)
                quadTo(453f, 720f, 440f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(538.5f, 621.5f)
                quadTo(530f, 613f, 530f, 600f)
                lineTo(530f, 510f)
                quadTo(530f, 486f, 548f, 468f)
                quadTo(566f, 450f, 590f, 450f)
                lineTo(791f, 450f)
                lineTo(739f, 397f)
                quadTo(731f, 388f, 730.5f, 376f)
                quadTo(730f, 364f, 739f, 355f)
                quadTo(748f, 346f, 760f, 346f)
                quadTo(772f, 346f, 781f, 355f)
                lineTo(885f, 459f)
                quadTo(894f, 468f, 894f, 480f)
                quadTo(894f, 492f, 885f, 501f)
                lineTo(782f, 604f)
                quadTo(773f, 613f, 760.5f, 613f)
                quadTo(748f, 613f, 739f, 604f)
                quadTo(730f, 595f, 730f, 583f)
                quadTo(730f, 571f, 739f, 562f)
                lineTo(791f, 510f)
                lineTo(590f, 510f)
                lineTo(590f, 600f)
                quadTo(590f, 613f, 581.5f, 621.5f)
                quadTo(573f, 630f, 560f, 630f)
                quadTo(547f, 630f, 538.5f, 621.5f)
                close()
            }
        }.build()
        return _BatteryAndroidShare!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidShare: ImageVector? = null
