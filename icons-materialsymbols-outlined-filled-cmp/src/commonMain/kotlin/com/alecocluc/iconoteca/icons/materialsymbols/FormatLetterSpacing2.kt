package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatLetterSpacing2: ImageVector
    get() {
        if (_FormatLetterSpacing2 != null) {
            return _FormatLetterSpacing2!!
        }
        _FormatLetterSpacing2 = ImageVector.Builder(
            name = "FormatLetterSpacing2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226f, 880f)
                lineTo(80f, 734f)
                lineTo(226f, 589f)
                lineTo(268f, 631f)
                lineTo(195f, 704f)
                lineTo(764f, 704f)
                lineTo(692f, 631f)
                lineTo(735f, 589f)
                lineTo(880f, 734f)
                lineTo(734f, 880f)
                lineTo(692f, 838f)
                lineTo(766f, 764f)
                lineTo(195f, 764f)
                lineTo(268f, 838f)
                lineTo(226f, 880f)
                close()
                moveTo(287f, 520f)
                lineTo(451f, 80f)
                lineTo(510f, 80f)
                lineTo(674f, 520f)
                lineTo(619f, 520f)
                lineTo(576f, 398f)
                lineTo(385f, 398f)
                lineTo(342f, 520f)
                lineTo(287f, 520f)
                close()
                moveTo(401f, 354f)
                lineTo(561f, 354f)
                lineTo(483f, 132f)
                lineTo(479f, 132f)
                lineTo(401f, 354f)
                close()
            }
        }.build()
        return _FormatLetterSpacing2!!
    }

@Suppress("ObjectPropertyName")
private var _FormatLetterSpacing2: ImageVector? = null
