package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowWarmUp: ImageVector
    get() {
        if (_ArrowWarmUp != null) {
            return _ArrowWarmUp!!
        }
        _ArrowWarmUp = ImageVector.Builder(
            name = "ArrowWarmUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.5f, 491.37f)
                quadTo(450f, 482.75f, 450f, 470f)
                lineTo(450f, 194f)
                lineTo(263f, 381f)
                quadTo(254f, 390f, 242f, 390f)
                quadTo(230f, 390f, 221f, 381f)
                quadTo(212f, 372f, 212f, 360f)
                quadTo(212f, 348f, 221f, 339f)
                lineTo(459f, 101f)
                quadTo(464f, 96f, 469.13f, 94f)
                quadTo(474.27f, 92f, 480.13f, 92f)
                quadTo(486f, 92f, 491f, 94f)
                quadTo(496f, 96f, 501f, 101f)
                lineTo(739f, 339f)
                quadTo(748f, 348f, 748f, 360.16f)
                quadTo(748f, 372.32f, 739.39f, 381.16f)
                quadTo(730f, 390f, 717.9f, 390f)
                quadTo(705.8f, 390f, 697f, 381f)
                lineTo(510f, 194f)
                lineTo(510f, 470f)
                quadTo(510f, 482.75f, 501.32f, 491.37f)
                quadTo(492.65f, 500f, 479.82f, 500f)
                quadTo(467f, 500f, 458.5f, 491.37f)
                close()
                moveTo(458.5f, 691.37f)
                quadTo(450f, 682.75f, 450f, 670f)
                lineTo(450f, 590f)
                quadTo(450f, 577.25f, 458.68f, 568.62f)
                quadTo(467.35f, 560f, 480.18f, 560f)
                quadTo(493f, 560f, 501.5f, 568.62f)
                quadTo(510f, 577.25f, 510f, 590f)
                lineTo(510f, 670f)
                quadTo(510f, 682.75f, 501.32f, 691.37f)
                quadTo(492.65f, 700f, 479.82f, 700f)
                quadTo(467f, 700f, 458.5f, 691.37f)
                close()
                moveTo(458.5f, 871.37f)
                quadTo(450f, 862.75f, 450f, 850f)
                lineTo(450f, 790f)
                quadTo(450f, 777.25f, 458.68f, 768.62f)
                quadTo(467.35f, 760f, 480.18f, 760f)
                quadTo(493f, 760f, 501.5f, 768.62f)
                quadTo(510f, 777.25f, 510f, 790f)
                lineTo(510f, 850f)
                quadTo(510f, 862.75f, 501.32f, 871.37f)
                quadTo(492.65f, 880f, 479.82f, 880f)
                quadTo(467f, 880f, 458.5f, 871.37f)
                close()
            }
        }.build()
        return _ArrowWarmUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowWarmUp: ImageVector? = null
