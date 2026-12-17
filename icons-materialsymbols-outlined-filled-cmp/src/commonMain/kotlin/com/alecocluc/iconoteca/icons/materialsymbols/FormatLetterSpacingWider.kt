package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatLetterSpacingWider: ImageVector
    get() {
        if (_FormatLetterSpacingWider != null) {
            return _FormatLetterSpacingWider!!
        }
        _FormatLetterSpacingWider = ImageVector.Builder(
            name = "FormatLetterSpacingWider",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(140f, 160f)
                lineTo(140f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(820f, 800f)
                lineTo(820f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(820f, 800f)
                close()
                moveTo(308f, 676f)
                lineTo(456f, 278f)
                lineTo(504f, 278f)
                lineTo(653f, 676f)
                lineTo(605f, 676f)
                lineTo(566f, 565f)
                lineTo(394f, 565f)
                lineTo(355f, 676f)
                lineTo(308f, 676f)
                close()
                moveTo(409f, 525f)
                lineTo(551f, 525f)
                lineTo(481f, 329f)
                lineTo(479f, 329f)
                lineTo(409f, 525f)
                close()
            }
        }.build()
        return _FormatLetterSpacingWider!!
    }

@Suppress("ObjectPropertyName")
private var _FormatLetterSpacingWider: ImageVector? = null
