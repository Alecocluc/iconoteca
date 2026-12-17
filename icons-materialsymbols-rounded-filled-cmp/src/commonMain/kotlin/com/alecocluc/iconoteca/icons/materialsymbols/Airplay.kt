package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Airplay: ImageVector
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
                moveTo(140f, 120f)
                lineTo(820f, 120f)
                quadTo(844.75f, 120f, 862.38f, 137.62f)
                quadTo(880f, 155.25f, 880f, 180f)
                lineTo(880f, 700f)
                quadTo(880f, 726f, 862.38f, 743.5f)
                quadTo(844.75f, 761f, 820f, 761f)
                lineTo(716f, 761f)
                quadTo(703.56f, 761f, 692.28f, 756f)
                quadTo(681f, 751f, 672.7f, 742.7f)
                lineTo(542.84f, 612.84f)
                quadTo(530f, 600f, 513.5f, 593f)
                quadTo(497f, 586f, 479f, 586f)
                quadTo(461f, 586f, 444.38f, 592.83f)
                quadTo(427.76f, 599.65f, 414.92f, 612.55f)
                lineTo(285f, 743f)
                quadTo(277f, 751f, 265.54f, 756f)
                quadTo(254.09f, 761f, 242f, 761f)
                lineTo(140f, 761f)
                quadTo(115.25f, 761f, 97.63f, 743.5f)
                quadTo(80f, 726f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 155.25f, 97.63f, 137.62f)
                quadTo(115.25f, 120f, 140f, 120f)
                close()
            }
        }.build()
        return _Airplay!!
    }

@Suppress("ObjectPropertyName")
private var _Airplay: ImageVector? = null
