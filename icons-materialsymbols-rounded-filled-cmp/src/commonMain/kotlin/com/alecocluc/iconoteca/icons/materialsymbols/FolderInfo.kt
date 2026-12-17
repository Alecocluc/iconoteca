package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FolderInfo: ImageVector
    get() {
        if (_FolderInfo != null) {
            return _FolderInfo!!
        }
        _FolderInfo = ImageVector.Builder(
            name = "FolderInfo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 456f)
                quadTo(880f, 474f, 863f, 481.5f)
                quadTo(846f, 489f, 831f, 477f)
                quadTo(799f, 454f, 762.04f, 442.5f)
                quadTo(725.07f, 431f, 686f, 431f)
                quadTo(580.39f, 431f, 506.2f, 505.49f)
                quadTo(432f, 579.98f, 432f, 686f)
                quadTo(432f, 705.02f, 435f, 723.51f)
                quadTo(438f, 742f, 443f, 760f)
                quadTo(448f, 774f, 439f, 787f)
                quadTo(430f, 800f, 416f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(548.5f, 823.5f)
                quadTo(492f, 767f, 492f, 686f)
                quadTo(492f, 605f, 548.5f, 548.5f)
                quadTo(605f, 492f, 686f, 492f)
                quadTo(767f, 492f, 823.5f, 548.5f)
                quadTo(880f, 605f, 880f, 686f)
                quadTo(880f, 767f, 823.5f, 823.5f)
                quadTo(767f, 880f, 686f, 880f)
                quadTo(605f, 880f, 548.5f, 823.5f)
                close()
                moveTo(700f, 800f)
                quadTo(706f, 794f, 706f, 786f)
                lineTo(706f, 666f)
                quadTo(706f, 658f, 700f, 652f)
                quadTo(694f, 646f, 686f, 646f)
                quadTo(678f, 646f, 672f, 652f)
                quadTo(666f, 658f, 666f, 666f)
                lineTo(666f, 786f)
                quadTo(666f, 794f, 672f, 800f)
                quadTo(678f, 806f, 686f, 806f)
                quadTo(694f, 806f, 700f, 800f)
                close()
                moveTo(700f, 600f)
                quadTo(706f, 594f, 706f, 586f)
                quadTo(706f, 578f, 700f, 572f)
                quadTo(694f, 566f, 686f, 566f)
                quadTo(678f, 566f, 672f, 572f)
                quadTo(666f, 578f, 666f, 586f)
                quadTo(666f, 594f, 672f, 600f)
                quadTo(678f, 606f, 686f, 606f)
                quadTo(694f, 606f, 700f, 600f)
                close()
            }
        }.build()
        return _FolderInfo!!
    }

@Suppress("ObjectPropertyName")
private var _FolderInfo: ImageVector? = null
