package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WaterBottle: ImageVector
    get() {
        if (_WaterBottle != null) {
            return _WaterBottle!!
        }
        _WaterBottle = ImageVector.Builder(
            name = "WaterBottle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(375f, 880f)
                quadTo(352f, 880f, 334.5f, 864f)
                quadTo(317f, 848f, 315f, 825f)
                lineTo(282f, 460f)
                quadTo(281f, 451f, 285.5f, 443.5f)
                quadTo(290f, 436f, 298f, 431f)
                lineTo(299f, 430f)
                quadTo(307f, 425f, 313f, 418f)
                quadTo(319f, 411f, 319f, 401f)
                quadTo(319f, 392f, 315f, 384f)
                quadTo(311f, 376f, 303f, 372f)
                lineTo(301f, 371f)
                quadTo(292f, 366f, 288f, 356.5f)
                quadTo(284f, 347f, 286f, 337f)
                lineTo(314f, 223f)
                quadTo(316f, 213f, 324f, 206.5f)
                quadTo(332f, 200f, 343f, 200f)
                lineTo(470f, 200f)
                lineTo(470f, 140f)
                lineTo(440f, 140f)
                quadTo(427f, 140f, 418.5f, 131.5f)
                quadTo(410f, 123f, 410f, 110f)
                quadTo(410f, 97f, 418.5f, 88.5f)
                quadTo(427f, 80f, 440f, 80f)
                lineTo(560f, 80f)
                quadTo(573f, 80f, 581.5f, 88.5f)
                quadTo(590f, 97f, 590f, 110f)
                quadTo(590f, 123f, 581.5f, 131.5f)
                quadTo(573f, 140f, 560f, 140f)
                lineTo(530f, 140f)
                lineTo(530f, 200f)
                lineTo(657f, 200f)
                quadTo(668f, 200f, 676f, 206.5f)
                quadTo(684f, 213f, 686f, 223f)
                lineTo(713f, 335f)
                quadTo(715f, 345f, 711f, 354.5f)
                quadTo(707f, 364f, 698f, 369f)
                lineTo(696f, 370f)
                quadTo(688f, 374f, 684f, 382f)
                quadTo(680f, 390f, 680f, 399f)
                quadTo(680f, 409f, 685.5f, 416.5f)
                quadTo(691f, 424f, 700f, 429f)
                quadTo(708f, 433f, 713f, 441f)
                quadTo(718f, 449f, 717f, 459f)
                lineTo(685f, 825f)
                quadTo(683f, 848f, 665.5f, 864f)
                quadTo(648f, 880f, 625f, 880f)
                lineTo(375f, 880f)
                close()
            }
        }.build()
        return _WaterBottle!!
    }

@Suppress("ObjectPropertyName")
private var _WaterBottle: ImageVector? = null
