package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SoundSampler: ImageVector
    get() {
        if (_SoundSampler != null) {
            return _SoundSampler!!
        }
        _SoundSampler = ImageVector.Builder(
            name = "SoundSampler",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166f, 726f)
                quadTo(125f, 675f, 102.5f, 612.5f)
                quadTo(80f, 550f, 80f, 480f)
                quadTo(80f, 322f, 185.5f, 209f)
                quadTo(291f, 96f, 444f, 82f)
                lineTo(444f, 142f)
                quadTo(316f, 156f, 228f, 251.5f)
                quadTo(140f, 347f, 140f, 480f)
                quadTo(140f, 537f, 158.5f, 589f)
                quadTo(177f, 641f, 209f, 684f)
                lineTo(166f, 726f)
                close()
                moveTo(480f, 880f)
                quadTo(407f, 880f, 342f, 855.5f)
                quadTo(277f, 831f, 224f, 787f)
                lineTo(266f, 744f)
                quadTo(311f, 780f, 365f, 800f)
                quadTo(419f, 820f, 480f, 820f)
                quadTo(541f, 820f, 595.5f, 799.5f)
                quadTo(650f, 779f, 695f, 743f)
                lineTo(737f, 786f)
                quadTo(685f, 830f, 619.5f, 855f)
                quadTo(554f, 880f, 480f, 880f)
                close()
                moveTo(795f, 726f)
                lineTo(752f, 684f)
                quadTo(784f, 641f, 802f, 589f)
                quadTo(820f, 537f, 820f, 480f)
                quadTo(820f, 348f, 733f, 252f)
                quadTo(646f, 156f, 517f, 142f)
                lineTo(517f, 82f)
                quadTo(671f, 96f, 775.5f, 209f)
                quadTo(880f, 322f, 880f, 480f)
                quadTo(880f, 550f, 857.5f, 612.5f)
                quadTo(835f, 675f, 795f, 726f)
                close()
                moveTo(387f, 641f)
                lineTo(387f, 299f)
                lineTo(655f, 470f)
                lineTo(387f, 641f)
                close()
            }
        }.build()
        return _SoundSampler!!
    }

@Suppress("ObjectPropertyName")
private var _SoundSampler: ImageVector? = null
