package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Gastroenterology: ImageVector
    get() {
        if (_Gastroenterology != null) {
            return _Gastroenterology!!
        }
        _Gastroenterology = ImageVector.Builder(
            name = "Gastroenterology",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 880f)
                quadTo(137.25f, 880f, 128.63f, 871.37f)
                quadTo(120f, 862.75f, 120f, 850f)
                lineTo(120f, 640f)
                quadTo(120f, 594.17f, 152.08f, 562.08f)
                quadTo(184.17f, 530f, 230f, 530f)
                lineTo(310f, 530f)
                quadTo(385f, 530f, 412.5f, 497f)
                quadTo(440f, 464f, 440f, 420f)
                quadTo(440f, 388f, 422.75f, 369f)
                quadTo(405.5f, 350f, 380f, 350f)
                quadTo(355.25f, 350f, 337.63f, 332.37f)
                quadTo(320f, 314.75f, 320f, 290f)
                lineTo(320f, 110f)
                quadTo(320f, 97.25f, 328.63f, 88.62f)
                quadTo(337.25f, 80f, 350f, 80f)
                lineTo(530f, 80f)
                quadTo(542.75f, 80f, 551.38f, 88.62f)
                quadTo(560f, 97.25f, 560f, 110f)
                lineTo(560f, 170f)
                quadTo(672f, 170f, 756f, 249f)
                quadTo(840f, 328f, 840f, 440f)
                lineTo(840f, 480f)
                quadTo(840f, 592f, 761f, 671f)
                quadTo(682f, 750f, 570f, 750f)
                lineTo(410f, 750f)
                quadTo(388.75f, 750f, 374.38f, 764.37f)
                quadTo(360f, 778.75f, 360f, 800f)
                lineTo(360f, 850f)
                quadTo(360f, 862.75f, 351.38f, 871.37f)
                quadTo(342.75f, 880f, 330f, 880f)
                lineTo(150f, 880f)
                close()
            }
        }.build()
        return _Gastroenterology!!
    }

@Suppress("ObjectPropertyName")
private var _Gastroenterology: ImageVector? = null
