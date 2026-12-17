package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Gastroenterology: ImageVector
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
                moveTo(120f, 880f)
                lineTo(120f, 640f)
                quadTo(120f, 594f, 152f, 562f)
                quadTo(184f, 530f, 230f, 530f)
                lineTo(310f, 530f)
                quadTo(385f, 530f, 412.5f, 497f)
                quadTo(440f, 464f, 440f, 420f)
                quadTo(440f, 388f, 422.5f, 369f)
                quadTo(405f, 350f, 380f, 350f)
                quadTo(355f, 350f, 337.5f, 332.5f)
                quadTo(320f, 315f, 320f, 290f)
                lineTo(320f, 80f)
                lineTo(560f, 80f)
                lineTo(560f, 170f)
                quadTo(672f, 170f, 756f, 249f)
                quadTo(840f, 328f, 840f, 440f)
                lineTo(840f, 480f)
                quadTo(840f, 592f, 761f, 671f)
                quadTo(682f, 750f, 570f, 750f)
                lineTo(410f, 750f)
                quadTo(389f, 750f, 374.5f, 764.5f)
                quadTo(360f, 779f, 360f, 800f)
                lineTo(360f, 880f)
                lineTo(120f, 880f)
                close()
            }
        }.build()
        return _Gastroenterology!!
    }

@Suppress("ObjectPropertyName")
private var _Gastroenterology: ImageVector? = null
