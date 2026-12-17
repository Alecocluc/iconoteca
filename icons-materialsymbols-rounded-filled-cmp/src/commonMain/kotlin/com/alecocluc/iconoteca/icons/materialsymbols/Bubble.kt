package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Bubble: ImageVector
    get() {
        if (_Bubble != null) {
            return _Bubble!!
        }
        _Bubble = ImageVector.Builder(
            name = "Bubble",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                quadTo(445f, 840f, 408.5f, 835f)
                quadTo(372f, 830f, 340f, 816f)
                quadTo(328f, 811f, 323.5f, 799.5f)
                quadTo(319f, 788f, 324f, 776f)
                quadTo(329f, 764f, 340.5f, 759.5f)
                quadTo(352f, 755f, 364f, 760f)
                quadTo(389f, 771f, 419.5f, 775.5f)
                quadTo(450f, 780f, 480f, 780f)
                quadTo(607f, 780f, 693.5f, 693.5f)
                quadTo(780f, 607f, 780f, 480f)
                quadTo(780f, 353f, 693.5f, 266.5f)
                quadTo(607f, 180f, 480f, 180f)
                quadTo(353f, 180f, 266.5f, 266.5f)
                quadTo(180f, 353f, 180f, 480f)
                quadTo(180f, 512f, 185f, 539.5f)
                quadTo(190f, 567f, 200f, 594f)
                quadTo(205f, 606f, 199.5f, 617f)
                quadTo(194f, 628f, 182f, 633f)
                quadTo(170f, 638f, 158.5f, 632.5f)
                quadTo(147f, 627f, 142f, 615f)
                quadTo(131f, 586f, 125.5f, 551.5f)
                quadTo(120f, 517f, 120f, 480f)
                quadTo(120f, 405f, 148f, 339.5f)
                quadTo(176f, 274f, 225f, 225f)
                quadTo(274f, 176f, 339.5f, 148f)
                quadTo(405f, 120f, 480f, 120f)
                quadTo(555f, 120f, 620.5f, 148f)
                quadTo(686f, 176f, 735f, 225f)
                quadTo(784f, 274f, 812f, 339.5f)
                quadTo(840f, 405f, 840f, 480f)
                quadTo(840f, 555f, 812f, 620.5f)
                quadTo(784f, 686f, 735f, 735f)
                quadTo(686f, 784f, 620.5f, 812f)
                quadTo(555f, 840f, 480f, 840f)
                close()
                moveTo(142f, 818f)
                quadTo(133f, 809f, 133f, 796.5f)
                quadTo(133f, 784f, 142f, 775f)
                lineTo(492f, 425f)
                lineTo(351f, 425f)
                quadTo(338f, 425f, 329.5f, 416.5f)
                quadTo(321f, 408f, 321f, 395f)
                quadTo(321f, 382f, 329.5f, 373.5f)
                quadTo(338f, 365f, 351f, 365f)
                lineTo(565f, 365f)
                quadTo(578f, 365f, 586.5f, 373.5f)
                quadTo(595f, 382f, 595f, 395f)
                lineTo(595f, 609f)
                quadTo(595f, 622f, 586.5f, 630.5f)
                quadTo(578f, 639f, 565f, 639f)
                quadTo(552f, 639f, 543.5f, 630.5f)
                quadTo(535f, 622f, 535f, 609f)
                lineTo(535f, 468f)
                lineTo(184f, 819f)
                quadTo(175f, 828f, 163f, 827.5f)
                quadTo(151f, 827f, 142f, 818f)
                close()
            }
        }.build()
        return _Bubble!!
    }

@Suppress("ObjectPropertyName")
private var _Bubble: ImageVector? = null
