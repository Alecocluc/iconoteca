package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.EmojiPeople: ImageVector
    get() {
        if (_EmojiPeople != null) {
            return _EmojiPeople!!
        }
        _EmojiPeople = ImageVector.Builder(
            name = "EmojiPeople",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(368f, 850f)
                lineTo(368f, 342f)
                quadTo(280f, 324f, 223.5f, 265f)
                quadTo(167f, 206f, 159f, 128f)
                quadTo(158f, 117f, 167f, 110.5f)
                quadTo(176f, 104f, 188f, 104f)
                quadTo(199f, 104f, 208.5f, 110.5f)
                quadTo(218f, 117f, 220f, 128f)
                quadTo(230f, 197f, 288f, 242.5f)
                quadTo(346f, 288f, 426f, 288f)
                lineTo(526f, 288f)
                quadTo(564f, 288f, 582f, 294.5f)
                quadTo(600f, 301f, 628f, 325f)
                lineTo(789f, 476f)
                quadTo(799f, 485f, 799f, 497.5f)
                quadTo(799f, 510f, 790f, 519f)
                quadTo(781f, 528f, 769f, 528f)
                quadTo(757f, 528f, 748f, 520f)
                lineTo(584f, 366f)
                lineTo(584f, 850f)
                quadTo(584f, 863f, 575.5f, 871.5f)
                quadTo(567f, 880f, 554f, 880f)
                quadTo(541f, 880f, 532.5f, 871.5f)
                quadTo(524f, 863f, 524f, 850f)
                lineTo(524f, 625f)
                lineTo(428f, 625f)
                lineTo(428f, 850f)
                quadTo(428f, 863f, 419.5f, 871.5f)
                quadTo(411f, 880f, 398f, 880f)
                quadTo(385f, 880f, 376.5f, 871.5f)
                quadTo(368f, 863f, 368f, 850f)
                close()
                moveTo(424.5f, 204.5f)
                quadTo(403f, 183f, 403f, 153f)
                quadTo(403f, 123f, 424.5f, 101.5f)
                quadTo(446f, 80f, 476f, 80f)
                quadTo(506f, 80f, 527.5f, 101.5f)
                quadTo(549f, 123f, 549f, 153f)
                quadTo(549f, 183f, 527.5f, 204.5f)
                quadTo(506f, 226f, 476f, 226f)
                quadTo(446f, 226f, 424.5f, 204.5f)
                close()
            }
        }.build()
        return _EmojiPeople!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiPeople: ImageVector? = null
