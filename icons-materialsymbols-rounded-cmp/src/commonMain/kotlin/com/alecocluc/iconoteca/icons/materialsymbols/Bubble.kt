package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Bubble: ImageVector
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
                quadTo(446f, 840f, 411f, 835.5f)
                quadTo(376f, 831f, 344f, 818f)
                quadTo(333f, 813f, 328f, 801f)
                quadTo(323f, 789f, 328f, 778f)
                quadTo(333f, 767f, 344.5f, 762f)
                quadTo(356f, 757f, 367f, 762f)
                quadTo(391f, 772f, 421f, 776f)
                quadTo(451f, 780f, 480f, 780f)
                quadTo(607f, 780f, 693.5f, 693.5f)
                quadTo(780f, 607f, 780f, 480f)
                quadTo(780f, 353f, 693.5f, 266.5f)
                quadTo(607f, 180f, 480f, 180f)
                quadTo(353f, 180f, 266.5f, 266.5f)
                quadTo(180f, 353f, 180f, 480f)
                quadTo(180f, 510f, 184f, 536.5f)
                quadTo(188f, 563f, 198f, 589f)
                quadTo(202f, 601f, 196.5f, 612.5f)
                quadTo(191f, 624f, 179f, 628f)
                quadTo(167f, 632f, 155.5f, 626f)
                quadTo(144f, 620f, 140f, 608f)
                quadTo(131f, 580f, 125.5f, 547.5f)
                quadTo(120f, 515f, 120f, 480f)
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
