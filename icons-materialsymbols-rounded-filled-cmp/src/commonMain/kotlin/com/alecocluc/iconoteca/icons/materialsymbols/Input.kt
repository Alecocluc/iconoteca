package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Input: ImageVector
    get() {
        if (_Input != null) {
            return _Input!!
        }
        _Input = ImageVector.Builder(
            name = "Input",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 601f)
                quadTo(80f, 588.25f, 88.68f, 579.62f)
                quadTo(97.35f, 571f, 110.18f, 571f)
                quadTo(123f, 571f, 131.5f, 579.62f)
                quadTo(140f, 588.25f, 140f, 601f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 361f)
                quadTo(140f, 373.75f, 131.32f, 382.37f)
                quadTo(122.65f, 391f, 109.82f, 391f)
                quadTo(97f, 391f, 88.5f, 382.37f)
                quadTo(80f, 373.75f, 80f, 361f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(519f, 511f)
                lineTo(110f, 511f)
                quadTo(97.25f, 511f, 88.63f, 502.32f)
                quadTo(80f, 493.65f, 80f, 480.82f)
                quadTo(80f, 468f, 88.63f, 459.5f)
                quadTo(97.25f, 451f, 110f, 451f)
                lineTo(519f, 451f)
                lineTo(437f, 369f)
                quadTo(428f, 360f, 428.42f, 347.9f)
                quadTo(428.83f, 335.8f, 438f, 327f)
                quadTo(447f, 318f, 459.5f, 318f)
                quadTo(472f, 318f, 481f, 327f)
                lineTo(614f, 460f)
                quadTo(623f, 469f, 623f, 481f)
                quadTo(623f, 493f, 614f, 502f)
                lineTo(480f, 636f)
                quadTo(471f, 645f, 459f, 644.5f)
                quadTo(447f, 644f, 437.61f, 635f)
                quadTo(429f, 626f, 429f, 613.5f)
                quadTo(429f, 601f, 438f, 592f)
                lineTo(519f, 511f)
                close()
            }
        }.build()
        return _Input!!
    }

@Suppress("ObjectPropertyName")
private var _Input: ImageVector? = null
