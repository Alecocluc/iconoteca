package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Airplay: ImageVector
    get() {
        if (_Airplay != null) {
            return _Airplay!!
        }
        _Airplay = ImageVector.Builder(
            name = "Airplay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 700f)
                quadTo(880f, 724.75f, 862.38f, 742.37f)
                quadTo(844.75f, 760f, 820f, 760f)
                lineTo(730f, 760f)
                quadTo(717.25f, 760f, 708.63f, 751.32f)
                quadTo(700f, 742.65f, 700f, 729.82f)
                quadTo(700f, 717f, 708.63f, 708.5f)
                quadTo(717.25f, 700f, 730f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                lineTo(229f, 700f)
                quadTo(241.75f, 700f, 250.38f, 708.68f)
                quadTo(259f, 717.35f, 259f, 730.18f)
                quadTo(259f, 743f, 250.38f, 751.5f)
                quadTo(241.75f, 760f, 229f, 760f)
                lineTo(140f, 760f)
                quadTo(115.25f, 760f, 97.63f, 742.37f)
                quadTo(80f, 724.75f, 80f, 700f)
                close()
                moveTo(328f, 841f)
                quadTo(317.27f, 841f, 311.13f, 834f)
                quadTo(305f, 827f, 305f, 818f)
                quadTo(305f, 813f, 306.5f, 809.5f)
                quadTo(308f, 806f, 312f, 802f)
                lineTo(459f, 655f)
                quadTo(464f, 650f, 469.5f, 648f)
                quadTo(475f, 646f, 480.5f, 646f)
                quadTo(486f, 646f, 491f, 648f)
                quadTo(496f, 650f, 501f, 655f)
                lineTo(648f, 802f)
                quadTo(651.89f, 805.91f, 653.44f, 810.2f)
                quadTo(655f, 814.5f, 655f, 818.41f)
                quadTo(655f, 827f, 649f, 833.5f)
                quadTo(643f, 840f, 632f, 841f)
                lineTo(328f, 841f)
                close()
                moveTo(480f, 470f)
                close()
            }
        }.build()
        return _Airplay!!
    }

@Suppress("ObjectPropertyName")
private var _Airplay: ImageVector? = null
