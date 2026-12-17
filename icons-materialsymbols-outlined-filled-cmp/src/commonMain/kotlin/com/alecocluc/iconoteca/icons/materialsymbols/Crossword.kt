package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Crossword: ImageVector
    get() {
        if (_Crossword != null) {
            return _Crossword!!
        }
        _Crossword = ImageVector.Builder(
            name = "Crossword",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(356f, 881f)
                lineTo(356f, 644f)
                lineTo(603f, 644f)
                lineTo(603f, 881f)
                lineTo(356f, 881f)
                close()
                moveTo(80f, 604f)
                lineTo(80f, 357f)
                lineTo(316f, 357f)
                lineTo(316f, 604f)
                lineTo(80f, 604f)
                close()
                moveTo(356f, 604f)
                lineTo(356f, 357f)
                lineTo(603f, 357f)
                lineTo(603f, 604f)
                lineTo(356f, 604f)
                close()
                moveTo(643f, 604f)
                lineTo(643f, 357f)
                lineTo(880f, 357f)
                lineTo(880f, 604f)
                lineTo(643f, 604f)
                close()
                moveTo(643f, 317f)
                lineTo(643f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 317f)
                lineTo(643f, 317f)
                close()
            }
        }.build()
        return _Crossword!!
    }

@Suppress("ObjectPropertyName")
private var _Crossword: ImageVector? = null
