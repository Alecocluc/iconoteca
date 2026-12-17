package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FoldedHands: ImageVector
    get() {
        if (_FoldedHands != null) {
            return _FoldedHands!!
        }
        _FoldedHands = ImageVector.Builder(
            name = "FoldedHands",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(631f, 640f)
                lineTo(631f, 538f)
                lineTo(582f, 448f)
                quadTo(564f, 450f, 552.5f, 463.5f)
                quadTo(541f, 477f, 541f, 495f)
                lineTo(541f, 722f)
                lineTo(637f, 880f)
                lineTo(567f, 880f)
                lineTo(481f, 739f)
                lineTo(481f, 495f)
                quadTo(481f, 460f, 501f, 432.5f)
                quadTo(521f, 405f, 553f, 394f)
                lineTo(487f, 272f)
                quadTo(467f, 234f, 470.5f, 192f)
                quadTo(474f, 150f, 503f, 121f)
                lineTo(563f, 61f)
                lineTo(841f, 385f)
                lineTo(881f, 880f)
                lineTo(820f, 880f)
                lineTo(782f, 408f)
                lineTo(560f, 149f)
                lineTo(546f, 163f)
                quadTo(532f, 177f, 529f, 196.5f)
                quadTo(526f, 216f, 535f, 233f)
                lineTo(691f, 523f)
                lineTo(691f, 640f)
                lineTo(631f, 640f)
                close()
                moveTo(270f, 640f)
                lineTo(270f, 523f)
                lineTo(426f, 233f)
                quadTo(435f, 216f, 432f, 196.5f)
                quadTo(429f, 177f, 415f, 163f)
                lineTo(401f, 149f)
                lineTo(179f, 408f)
                lineTo(141f, 880f)
                lineTo(80f, 880f)
                lineTo(120f, 385f)
                lineTo(398f, 61f)
                lineTo(458f, 121f)
                quadTo(487f, 150f, 490.5f, 192f)
                quadTo(494f, 234f, 474f, 272f)
                lineTo(408f, 394f)
                quadTo(440f, 405f, 460f, 432.5f)
                quadTo(480f, 460f, 480f, 495f)
                lineTo(480f, 739f)
                lineTo(394f, 880f)
                lineTo(324f, 880f)
                lineTo(420f, 722f)
                lineTo(420f, 495f)
                quadTo(420f, 477f, 408.5f, 463.5f)
                quadTo(397f, 450f, 379f, 448f)
                lineTo(330f, 538f)
                lineTo(330f, 640f)
                lineTo(270f, 640f)
                close()
            }
        }.build()
        return _FoldedHands!!
    }

@Suppress("ObjectPropertyName")
private var _FoldedHands: ImageVector? = null
