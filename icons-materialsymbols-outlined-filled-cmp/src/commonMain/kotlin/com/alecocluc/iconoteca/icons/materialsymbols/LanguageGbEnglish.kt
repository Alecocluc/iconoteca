package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LanguageGbEnglish: ImageVector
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
                moveTo(180f, 680f)
                quadTo(155.25f, 680f, 137.63f, 662.37f)
                quadTo(120f, 644.75f, 120f, 620f)
                lineTo(120f, 340f)
                quadTo(120f, 315.25f, 137.63f, 297.62f)
                quadTo(155.25f, 280f, 180f, 280f)
                lineTo(360f, 280f)
                quadTo(386f, 280f, 405.5f, 297f)
                quadTo(425f, 314f, 429f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                lineTo(370f, 620f)
                lineTo(370f, 510f)
                lineTo(290f, 510f)
                lineTo(290f, 450f)
                lineTo(430f, 450f)
                lineTo(430f, 620f)
                quadTo(430f, 644.75f, 412.38f, 662.37f)
                quadTo(394.75f, 680f, 370f, 680f)
                lineTo(180f, 680f)
                close()
                moveTo(530f, 680f)
                lineTo(530f, 280f)
                lineTo(780f, 280f)
                quadTo(804.75f, 280f, 822.38f, 297.62f)
                quadTo(840f, 315.25f, 840f, 340f)
                lineTo(840f, 430f)
                quadTo(840f, 450f, 825f, 465f)
                quadTo(810f, 480f, 790f, 480f)
                quadTo(810f, 480f, 825f, 495f)
                quadTo(840f, 510f, 840f, 530f)
                lineTo(840f, 620f)
                quadTo(840f, 644.75f, 822.38f, 662.37f)
                quadTo(804.75f, 680f, 780f, 680f)
                lineTo(530f, 680f)
                close()
            }
        }.build()
        return _LanguageGbEnglish!!
    }

@Suppress("ObjectPropertyName")
private var _LanguageGbEnglish: ImageVector? = null
