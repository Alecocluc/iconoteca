package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Tenancy: ImageVector
    get() {
        if (_Tenancy != null) {
            return _Tenancy!!
        }
        _Tenancy = ImageVector.Builder(
            name = "Tenancy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(75f, 805f)
                quadTo(40f, 770f, 40f, 720f)
                quadTo(40f, 670f, 75f, 635f)
                quadTo(110f, 600f, 160f, 600f)
                quadTo(171f, 600f, 182f, 602f)
                quadTo(193f, 604f, 204f, 608f)
                lineTo(364f, 389f)
                quadTo(344f, 367f, 332f, 339.5f)
                quadTo(320f, 312f, 320f, 280f)
                quadTo(320f, 214f, 367f, 167f)
                quadTo(414f, 120f, 480f, 120f)
                quadTo(546f, 120f, 593f, 167f)
                quadTo(640f, 214f, 640f, 280f)
                quadTo(640f, 312f, 628f, 339.5f)
                quadTo(616f, 367f, 596f, 389f)
                lineTo(756f, 609f)
                quadTo(767f, 604f, 777.5f, 602f)
                quadTo(788f, 600f, 800f, 600f)
                quadTo(850f, 600f, 885f, 635f)
                quadTo(920f, 670f, 920f, 720f)
                quadTo(920f, 770f, 885f, 805f)
                quadTo(850f, 840f, 800f, 840f)
                quadTo(750f, 840f, 715f, 805f)
                quadTo(680f, 770f, 680f, 720f)
                quadTo(680f, 698f, 687.5f, 679f)
                quadTo(695f, 660f, 708f, 644f)
                lineTo(548f, 425f)
                quadTo(539f, 430f, 529.5f, 432.5f)
                quadTo(520f, 435f, 510f, 437f)
                lineTo(510f, 604f)
                quadTo(549f, 614f, 574.5f, 646f)
                quadTo(600f, 678f, 600f, 720f)
                quadTo(600f, 770f, 565f, 805f)
                quadTo(530f, 840f, 480f, 840f)
                quadTo(430f, 840f, 395f, 805f)
                quadTo(360f, 770f, 360f, 720f)
                quadTo(360f, 678f, 385.5f, 646f)
                quadTo(411f, 614f, 450f, 604f)
                lineTo(450f, 437f)
                quadTo(440f, 435f, 430.5f, 432.5f)
                quadTo(421f, 430f, 412f, 425f)
                lineTo(252f, 644f)
                quadTo(265f, 660f, 272.5f, 679f)
                quadTo(280f, 698f, 280f, 720f)
                quadTo(280f, 770f, 245f, 805f)
                quadTo(210f, 840f, 160f, 840f)
                quadTo(110f, 840f, 75f, 805f)
                close()
            }
        }.build()
        return _Tenancy!!
    }

@Suppress("ObjectPropertyName")
private var _Tenancy: ImageVector? = null
