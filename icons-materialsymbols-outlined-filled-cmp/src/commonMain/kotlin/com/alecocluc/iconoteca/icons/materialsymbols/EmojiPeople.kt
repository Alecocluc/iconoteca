package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EmojiPeople: ImageVector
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
                moveTo(368f, 880f)
                lineTo(368f, 342f)
                quadTo(273f, 322f, 215.5f, 256.5f)
                quadTo(158f, 191f, 158f, 104f)
                lineTo(218f, 104f)
                quadTo(218f, 182f, 278.5f, 235f)
                quadTo(339f, 288f, 426f, 288f)
                lineTo(526f, 288f)
                quadTo(564f, 288f, 582f, 294.5f)
                quadTo(600f, 301f, 628f, 325f)
                lineTo(812f, 497f)
                lineTo(769f, 540f)
                lineTo(584f, 366f)
                lineTo(584f, 880f)
                lineTo(524f, 880f)
                lineTo(524f, 625f)
                lineTo(428f, 625f)
                lineTo(428f, 880f)
                lineTo(368f, 880f)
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
