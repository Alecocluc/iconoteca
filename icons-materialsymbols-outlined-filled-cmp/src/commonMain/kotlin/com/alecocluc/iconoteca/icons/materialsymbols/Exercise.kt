package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Exercise: ImageVector
    get() {
        if (_Exercise != null) {
            return _Exercise!!
        }
        _Exercise = ImageVector.Builder(
            name = "Exercise",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(826f, 375f)
                lineTo(584f, 133f)
                lineTo(614f, 102f)
                quadTo(637f, 79f, 671f, 79.5f)
                quadTo(705f, 80f, 728f, 103f)
                lineTo(857f, 232f)
                quadTo(880f, 255f, 880f, 288.5f)
                quadTo(880f, 322f, 857f, 345f)
                lineTo(826f, 375f)
                close()
                moveTo(346f, 856f)
                quadTo(323f, 879f, 289.5f, 879f)
                quadTo(256f, 879f, 233f, 856f)
                lineTo(90f, 713f)
                quadTo(73f, 696f, 73f, 670.5f)
                quadTo(73f, 645f, 90f, 628f)
                lineTo(134f, 584f)
                lineTo(376f, 826f)
                lineTo(346f, 856f)
                close()
                moveTo(484f, 849f)
                quadTo(475f, 858f, 463f, 858f)
                quadTo(451f, 858f, 442f, 849f)
                lineTo(111f, 518f)
                quadTo(102f, 509f, 102f, 497f)
                quadTo(102f, 485f, 111f, 476f)
                lineTo(204f, 383f)
                quadTo(213f, 374f, 225f, 374f)
                quadTo(237f, 374f, 246f, 383f)
                lineTo(323f, 460f)
                lineTo(461f, 322f)
                lineTo(384f, 245f)
                quadTo(375f, 236f, 375f, 224f)
                quadTo(375f, 212f, 384f, 203f)
                lineTo(476f, 110f)
                quadTo(485f, 101f, 497.5f, 101f)
                quadTo(510f, 101f, 519f, 110f)
                lineTo(850f, 441f)
                quadTo(859f, 450f, 859f, 462.5f)
                quadTo(859f, 475f, 850f, 484f)
                lineTo(757f, 576f)
                quadTo(748f, 585f, 736f, 585f)
                quadTo(724f, 585f, 715f, 576f)
                lineTo(638f, 499f)
                lineTo(500f, 637f)
                lineTo(577f, 714f)
                quadTo(586f, 723f, 586f, 735f)
                quadTo(586f, 747f, 577f, 756f)
                lineTo(484f, 849f)
                close()
            }
        }.build()
        return _Exercise!!
    }

@Suppress("ObjectPropertyName")
private var _Exercise: ImageVector? = null
