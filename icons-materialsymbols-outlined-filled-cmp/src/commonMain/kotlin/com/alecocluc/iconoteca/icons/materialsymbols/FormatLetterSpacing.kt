package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatLetterSpacing: ImageVector
    get() {
        if (_FormatLetterSpacing != null) {
            return _FormatLetterSpacing!!
        }
        _FormatLetterSpacing = ImageVector.Builder(
            name = "FormatLetterSpacing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(307f, 880f)
                lineTo(161f, 734f)
                lineTo(307f, 589f)
                lineTo(349f, 631f)
                lineTo(275f, 704f)
                lineTo(685f, 704f)
                lineTo(613f, 631f)
                lineTo(655f, 589f)
                lineTo(800f, 734f)
                lineTo(654f, 880f)
                lineTo(612f, 838f)
                lineTo(686f, 764f)
                lineTo(276f, 764f)
                lineTo(348f, 838f)
                lineTo(307f, 880f)
                close()
                moveTo(200f, 480f)
                lineTo(200f, 80f)
                lineTo(260f, 80f)
                lineTo(260f, 480f)
                lineTo(200f, 480f)
                close()
                moveTo(450f, 480f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 480f)
                lineTo(450f, 480f)
                close()
                moveTo(700f, 480f)
                lineTo(700f, 80f)
                lineTo(760f, 80f)
                lineTo(760f, 480f)
                lineTo(700f, 480f)
                close()
            }
        }.build()
        return _FormatLetterSpacing!!
    }

@Suppress("ObjectPropertyName")
private var _FormatLetterSpacing: ImageVector? = null
