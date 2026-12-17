package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NightSightAuto: ImageVector
    get() {
        if (_NightSightAuto != null) {
            return _NightSightAuto!!
        }
        _NightSightAuto = ImageVector.Builder(
            name = "NightSightAuto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 830f)
                quadTo(311f, 830f, 220.5f, 739.5f)
                quadTo(130f, 649f, 130f, 520f)
                quadTo(130f, 464f, 148.5f, 414f)
                quadTo(167f, 364f, 200f, 323.5f)
                quadTo(233f, 283f, 279f, 256f)
                quadTo(325f, 229f, 380f, 220f)
                quadTo(399f, 217f, 409.5f, 232f)
                quadTo(420f, 247f, 411f, 264f)
                quadTo(399f, 286f, 394.5f, 310.5f)
                quadTo(390f, 335f, 390f, 360f)
                quadTo(390f, 464f, 463f, 537f)
                quadTo(536f, 610f, 640f, 610f)
                quadTo(651f, 610f, 661f, 609.5f)
                quadTo(671f, 609f, 682f, 606f)
                quadTo(701f, 600f, 714.5f, 614f)
                quadTo(728f, 628f, 721f, 645f)
                quadTo(689f, 732f, 611f, 781f)
                quadTo(533f, 830f, 440f, 830f)
                close()
                moveTo(658f, 356f)
                lineTo(638f, 413f)
                quadTo(634f, 424f, 625.5f, 430f)
                quadTo(617f, 436f, 606f, 436f)
                quadTo(589f, 436f, 578.5f, 422f)
                quadTo(568f, 408f, 574f, 391f)
                lineTo(675f, 104f)
                quadTo(679f, 93f, 688.5f, 86.5f)
                quadTo(698f, 80f, 710f, 80f)
                lineTo(736f, 80f)
                quadTo(748f, 80f, 757.5f, 86.5f)
                quadTo(767f, 93f, 771f, 104f)
                lineTo(872f, 391f)
                quadTo(878f, 408f, 867.5f, 422f)
                quadTo(857f, 436f, 840f, 436f)
                quadTo(829f, 436f, 820.5f, 430f)
                quadTo(812f, 424f, 808f, 413f)
                lineTo(788f, 356f)
                lineTo(658f, 356f)
                close()
                moveTo(674f, 306f)
                lineTo(772f, 306f)
                lineTo(723f, 151f)
                lineTo(674f, 306f)
                close()
            }
        }.build()
        return _NightSightAuto!!
    }

@Suppress("ObjectPropertyName")
private var _NightSightAuto: ImageVector? = null
