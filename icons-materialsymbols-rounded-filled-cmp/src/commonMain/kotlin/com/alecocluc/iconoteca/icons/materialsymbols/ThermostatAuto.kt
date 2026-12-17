package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ThermostatAuto: ImageVector
    get() {
        if (_ThermostatAuto != null) {
            return _ThermostatAuto!!
        }
        _ThermostatAuto = ImageVector.Builder(
            name = "ThermostatAuto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(626f, 414f)
                lineTo(589f, 509f)
                quadTo(586f, 517f, 579.5f, 521.5f)
                quadTo(573f, 526f, 565f, 526f)
                quadTo(551f, 526f, 543.5f, 514.5f)
                quadTo(536f, 503f, 541f, 490f)
                lineTo(671f, 157f)
                quadTo(674f, 150f, 680f, 145.5f)
                quadTo(686f, 141f, 694f, 141f)
                lineTo(713f, 141f)
                quadTo(721f, 141f, 727f, 145.5f)
                quadTo(733f, 150f, 736f, 157f)
                lineTo(866f, 491f)
                quadTo(871f, 504f, 863.5f, 515f)
                quadTo(856f, 526f, 842f, 526f)
                quadTo(834f, 526f, 827.5f, 521.5f)
                quadTo(821f, 517f, 818f, 509f)
                lineTo(781f, 414f)
                lineTo(626f, 414f)
                close()
                moveTo(642f, 367f)
                lineTo(765f, 367f)
                lineTo(711f, 219f)
                lineTo(696f, 219f)
                lineTo(642f, 367f)
                close()
                moveTo(167f, 786f)
                quadTo(114f, 733f, 114f, 657f)
                quadTo(114f, 609f, 138f, 566.5f)
                quadTo(162f, 524f, 204f, 498f)
                lineTo(204f, 212f)
                quadTo(204f, 174f, 231f, 147f)
                quadTo(258f, 120f, 296f, 120f)
                quadTo(334f, 120f, 361f, 147f)
                quadTo(388f, 174f, 388f, 212f)
                lineTo(388f, 498f)
                quadTo(430f, 524f, 454f, 566.5f)
                quadTo(478f, 609f, 478f, 657f)
                quadTo(478f, 733f, 425f, 786f)
                quadTo(372f, 839f, 296f, 839f)
                quadTo(220f, 839f, 167f, 786f)
                close()
                moveTo(174f, 657f)
                lineTo(418f, 657f)
                quadTo(418f, 617f, 399f, 585.5f)
                quadTo(380f, 554f, 348f, 540f)
                lineTo(328f, 531f)
                lineTo(328f, 212f)
                quadTo(328f, 198f, 319f, 189f)
                quadTo(310f, 180f, 296f, 180f)
                quadTo(282f, 180f, 273f, 189f)
                quadTo(264f, 198f, 264f, 212f)
                lineTo(264f, 531f)
                lineTo(244f, 540f)
                quadTo(212f, 554f, 193f, 586f)
                quadTo(174f, 618f, 174f, 657f)
                close()
            }
        }.build()
        return _ThermostatAuto!!
    }

@Suppress("ObjectPropertyName")
private var _ThermostatAuto: ImageVector? = null
