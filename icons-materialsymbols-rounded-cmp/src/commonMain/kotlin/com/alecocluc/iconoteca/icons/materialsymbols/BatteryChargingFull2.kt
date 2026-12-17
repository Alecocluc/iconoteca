package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BatteryChargingFull2: ImageVector
    get() {
        if (_BatteryChargingFull2 != null) {
            return _BatteryChargingFull2!!
        }
        _BatteryChargingFull2 = ImageVector.Builder(
            name = "BatteryChargingFull2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 610f)
                lineTo(150f, 350f)
                lineTo(150f, 610f)
                close()
                moveTo(120f, 670f)
                quadTo(108f, 670f, 99f, 661f)
                quadTo(90f, 652f, 90f, 640f)
                lineTo(90f, 320f)
                quadTo(90f, 308f, 99f, 299f)
                quadTo(108f, 290f, 120f, 290f)
                lineTo(575f, 290f)
                quadTo(588f, 290f, 596.5f, 298.5f)
                quadTo(605f, 307f, 605f, 320f)
                quadTo(605f, 333f, 596.5f, 341.5f)
                quadTo(588f, 350f, 575f, 350f)
                lineTo(150f, 350f)
                lineTo(150f, 610f)
                lineTo(553f, 610f)
                quadTo(566f, 610f, 574.5f, 618.5f)
                quadTo(583f, 627f, 583f, 640f)
                quadTo(583f, 653f, 574.5f, 661.5f)
                quadTo(566f, 670f, 553f, 670f)
                lineTo(120f, 670f)
                close()
                moveTo(707f, 510f)
                lineTo(612f, 510f)
                quadTo(602f, 510f, 598f, 502f)
                quadTo(594f, 494f, 600f, 486f)
                lineTo(726f, 329f)
                quadTo(730f, 324f, 734.5f, 323f)
                quadTo(739f, 322f, 744f, 324f)
                quadTo(749f, 326f, 751f, 330.5f)
                quadTo(753f, 335f, 752f, 341f)
                lineTo(733f, 450f)
                lineTo(828f, 450f)
                quadTo(838f, 450f, 842f, 458f)
                quadTo(846f, 466f, 840f, 474f)
                lineTo(714f, 631f)
                quadTo(710f, 636f, 705.5f, 636.5f)
                quadTo(701f, 637f, 696f, 635f)
                quadTo(691f, 633f, 689f, 629f)
                quadTo(687f, 625f, 688f, 619f)
                lineTo(707f, 510f)
                close()
            }
        }.build()
        return _BatteryChargingFull2!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryChargingFull2: ImageVector? = null
