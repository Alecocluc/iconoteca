package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.LanguageSpanish: ImageVector
    get() {
        if (_LanguageSpanish != null) {
            return _LanguageSpanish!!
        }
        _LanguageSpanish = ImageVector.Builder(
            name = "LanguageSpanish",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 680f)
                lineTo(520f, 580f)
                lineTo(580f, 580f)
                lineTo(580f, 620f)
                lineTo(740f, 620f)
                lineTo(740f, 510f)
                lineTo(520f, 510f)
                lineTo(520f, 280f)
                lineTo(800f, 280f)
                lineTo(800f, 380f)
                lineTo(740f, 380f)
                lineTo(740f, 340f)
                lineTo(580f, 340f)
                lineTo(580f, 450f)
                lineTo(800f, 450f)
                lineTo(800f, 680f)
                lineTo(520f, 680f)
                close()
                moveTo(160f, 280f)
                lineTo(440f, 280f)
                lineTo(440f, 340f)
                lineTo(220f, 340f)
                lineTo(220f, 450f)
                lineTo(400f, 450f)
                lineTo(400f, 510f)
                lineTo(220f, 510f)
                lineTo(220f, 620f)
                lineTo(440f, 620f)
                lineTo(440f, 680f)
                lineTo(160f, 680f)
                lineTo(160f, 280f)
                close()
            }
        }.build()
        return _LanguageSpanish!!
    }

@Suppress("ObjectPropertyName")
private var _LanguageSpanish: ImageVector? = null
