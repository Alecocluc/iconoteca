package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.LanguageGbEnglish: ImageVector
    get() {
        if (_LanguageGbEnglish != null) {
            return _LanguageGbEnglish!!
        }
        _LanguageGbEnglish = ImageVector.Builder(
            name = "LanguageGbEnglish",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(590f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 510f)
                lineTo(590f, 510f)
                lineTo(590f, 620f)
                close()
                moveTo(590f, 450f)
                lineTo(780f, 450f)
                lineTo(780f, 340f)
                lineTo(590f, 340f)
                lineTo(590f, 450f)
                close()
                moveTo(120f, 680f)
                lineTo(120f, 280f)
                lineTo(429f, 280f)
                lineTo(429f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                lineTo(370f, 620f)
                lineTo(370f, 510f)
                lineTo(290f, 510f)
                lineTo(290f, 450f)
                lineTo(430f, 450f)
                lineTo(430f, 680f)
                lineTo(120f, 680f)
                close()
                moveTo(530f, 680f)
                lineTo(530f, 280f)
                lineTo(800f, 280f)
                lineTo(840f, 320f)
                lineTo(840f, 440f)
                lineTo(800f, 480f)
                lineTo(840f, 520f)
                lineTo(840f, 640f)
                lineTo(800f, 680f)
                lineTo(530f, 680f)
                close()
            }
        }.build()
        return _LanguageGbEnglish!!
    }

@Suppress("ObjectPropertyName")
private var _LanguageGbEnglish: ImageVector? = null
