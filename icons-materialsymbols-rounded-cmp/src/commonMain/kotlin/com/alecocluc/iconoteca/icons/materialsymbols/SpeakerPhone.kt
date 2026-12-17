package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SpeakerPhone: ImageVector
    get() {
        if (_SpeakerPhone != null) {
            return _SpeakerPhone!!
        }
        _SpeakerPhone = ImageVector.Builder(
            name = "SpeakerPhone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 219f)
                quadTo(438f, 219f, 396.5f, 231f)
                quadTo(355f, 243f, 319f, 268f)
                quadTo(308.21f, 276f, 295.1f, 275f)
                quadTo(282f, 274f, 273f, 265f)
                quadTo(264f, 256f, 265f, 244.5f)
                quadTo(266f, 233f, 276f, 225f)
                quadTo(318f, 194f, 370f, 176.5f)
                quadTo(422f, 159f, 480f, 159f)
                quadTo(538f, 159f, 590f, 176.5f)
                quadTo(642f, 194f, 684f, 225f)
                quadTo(694f, 233f, 694.5f, 244.5f)
                quadTo(695f, 256f, 686f, 265f)
                quadTo(677f, 274f, 664.25f, 275f)
                quadTo(651.5f, 276f, 641f, 268f)
                quadTo(605f, 243f, 563.5f, 231f)
                quadTo(522f, 219f, 480f, 219f)
                close()
                moveTo(349f, 121f)
                quadTo(288f, 143f, 237f, 183f)
                quadTo(226f, 191f, 213.5f, 191.5f)
                quadTo(201f, 192f, 192f, 183f)
                quadTo(183f, 174f, 183.5f, 161f)
                quadTo(184f, 148f, 194f, 140f)
                quadTo(251f, 94f, 326.5f, 66.5f)
                quadTo(402f, 39f, 480f, 39f)
                quadTo(558f, 39f, 633.5f, 66.5f)
                quadTo(709f, 94f, 766f, 140f)
                quadTo(776f, 148f, 777f, 160.83f)
                quadTo(778f, 173.67f, 769f, 183f)
                quadTo(760f, 192f, 747f, 191.5f)
                quadTo(734f, 191f, 723f, 183f)
                quadTo(672f, 143f, 611f, 121f)
                quadTo(550f, 99f, 480f, 99f)
                quadTo(410f, 99f, 349f, 121f)
                close()
                moveTo(369f, 880f)
                quadTo(345f, 880f, 327f, 862f)
                quadTo(309f, 844f, 309f, 820f)
                lineTo(309f, 441f)
                quadTo(309f, 417f, 327f, 399f)
                quadTo(345f, 381f, 369f, 381f)
                lineTo(590f, 381f)
                quadTo(614f, 381f, 632f, 399f)
                quadTo(650f, 417f, 650f, 441f)
                lineTo(650f, 820f)
                quadTo(650f, 844f, 632f, 862f)
                quadTo(614f, 880f, 590f, 880f)
                lineTo(369f, 880f)
                close()
                moveTo(590f, 820f)
                lineTo(590f, 441f)
                lineTo(369f, 441f)
                lineTo(369f, 820f)
                lineTo(590f, 820f)
                close()
                moveTo(590f, 820f)
                lineTo(369f, 820f)
                lineTo(590f, 820f)
                close()
            }
        }.build()
        return _SpeakerPhone!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerPhone: ImageVector? = null
