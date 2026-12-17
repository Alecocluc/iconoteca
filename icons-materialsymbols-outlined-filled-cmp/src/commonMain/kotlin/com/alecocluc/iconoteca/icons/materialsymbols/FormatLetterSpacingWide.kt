package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatLetterSpacingWide: ImageVector
    get() {
        if (_FormatLetterSpacingWide != null) {
            return _FormatLetterSpacingWide!!
        }
        _FormatLetterSpacingWide = ImageVector.Builder(
            name = "FormatLetterSpacingWide",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 160f)
                lineTo(180f, 160f)
                lineTo(180f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(780f, 800f)
                lineTo(780f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 800f)
                lineTo(780f, 800f)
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
        return _FormatLetterSpacingWide!!
    }

@Suppress("ObjectPropertyName")
private var _FormatLetterSpacingWide: ImageVector? = null
