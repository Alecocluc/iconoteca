package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HowToReg: ImageVector
    get() {
        if (_HowToReg != null) {
            return _HowToReg!!
        }
        _HowToReg = ImageVector.Builder(
            name = "HowToReg",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(292f, 436f)
                quadTo(250f, 394f, 250f, 328f)
                quadTo(250f, 262f, 292f, 220f)
                quadTo(334f, 178f, 400f, 178f)
                quadTo(466f, 178f, 508f, 220f)
                quadTo(550f, 262f, 550f, 328f)
                quadTo(550f, 394f, 508f, 436f)
                quadTo(466f, 478f, 400f, 478f)
                quadTo(334f, 478f, 292f, 436f)
                close()
                moveTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 706f)
                quadTo(80f, 672f, 97f, 643.5f)
                quadTo(114f, 615f, 148f, 600f)
                quadTo(220f, 568f, 280f, 554f)
                quadTo(340f, 540f, 400f, 540f)
                quadTo(417f, 540f, 435.5f, 541f)
                quadTo(454f, 542f, 473f, 545f)
                quadTo(491f, 547f, 496.5f, 565f)
                quadTo(502f, 583f, 488f, 597f)
                lineTo(465f, 621f)
                quadTo(439f, 647f, 440.5f, 685f)
                quadTo(442f, 723f, 468f, 749f)
                quadTo(482f, 763f, 474.5f, 781.5f)
                quadTo(467f, 800f, 447f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(625f, 732f)
                lineTo(817f, 540f)
                quadTo(826f, 531f, 838f, 531f)
                quadTo(850f, 531f, 859f, 540f)
                quadTo(868f, 549f, 868f, 561f)
                quadTo(868f, 573f, 859f, 582f)
                lineTo(646f, 795f)
                quadTo(637f, 804f, 625f, 804f)
                quadTo(613f, 804f, 604f, 795f)
                lineTo(505f, 696f)
                quadTo(496f, 687f, 496f, 675f)
                quadTo(496f, 663f, 505f, 654f)
                quadTo(514f, 645f, 526f, 645f)
                quadTo(538f, 645f, 547f, 654f)
                lineTo(625f, 732f)
                close()
            }
        }.build()
        return _HowToReg!!
    }

@Suppress("ObjectPropertyName")
private var _HowToReg: ImageVector? = null
