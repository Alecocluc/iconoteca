package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LanguageUsDvorak: ImageVector
    get() {
        if (_LanguageUsDvorak != null) {
            return _LanguageUsDvorak!!
        }
        _LanguageUsDvorak = ImageVector.Builder(
            name = "LanguageUsDvorak",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 620f)
                lineTo(370f, 620f)
                lineTo(370f, 340f)
                lineTo(220f, 340f)
                lineTo(220f, 620f)
                close()
                moveTo(160f, 680f)
                lineTo(160f, 280f)
                lineTo(370f, 280f)
                quadTo(395f, 280f, 412.5f, 297.62f)
                quadTo(430f, 315.25f, 430f, 340f)
                lineTo(430f, 620f)
                quadTo(430f, 644.75f, 412.38f, 662.37f)
                quadTo(394.75f, 680f, 370f, 680f)
                lineTo(160f, 680f)
                close()
                moveTo(634f, 680f)
                lineTo(494f, 280f)
                lineTo(554f, 280f)
                lineTo(668f, 599f)
                lineTo(781f, 280f)
                lineTo(841f, 280f)
                lineTo(700f, 680f)
                lineTo(634f, 680f)
                close()
            }
        }.build()
        return _LanguageUsDvorak!!
    }

@Suppress("ObjectPropertyName")
private var _LanguageUsDvorak: ImageVector? = null
