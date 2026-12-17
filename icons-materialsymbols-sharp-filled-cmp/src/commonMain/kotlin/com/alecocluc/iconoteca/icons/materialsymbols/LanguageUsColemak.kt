package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.LanguageUsColemak: ImageVector
    get() {
        if (_LanguageUsColemak != null) {
            return _LanguageUsColemak!!
        }
        _LanguageUsColemak = ImageVector.Builder(
            name = "LanguageUsColemak",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(570f, 620f)
                lineTo(740f, 620f)
                lineTo(740f, 340f)
                lineTo(570f, 340f)
                lineTo(570f, 620f)
                close()
                moveTo(160f, 680f)
                lineTo(160f, 280f)
                lineTo(420f, 280f)
                lineTo(420f, 340f)
                lineTo(220f, 340f)
                lineTo(220f, 620f)
                lineTo(420f, 620f)
                lineTo(420f, 680f)
                lineTo(160f, 680f)
                close()
                moveTo(510f, 680f)
                lineTo(510f, 280f)
                lineTo(800f, 280f)
                lineTo(800f, 680f)
                lineTo(510f, 680f)
                close()
            }
        }.build()
        return _LanguageUsColemak!!
    }

@Suppress("ObjectPropertyName")
private var _LanguageUsColemak: ImageVector? = null
