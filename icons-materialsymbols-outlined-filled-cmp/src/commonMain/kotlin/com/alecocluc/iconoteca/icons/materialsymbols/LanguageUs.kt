package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LanguageUs: ImageVector
    get() {
        if (_LanguageUs != null) {
            return _LanguageUs!!
        }
        _LanguageUs = ImageVector.Builder(
            name = "LanguageUs",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 680f)
                quadTo(196f, 680f, 178f, 662f)
                quadTo(160f, 644f, 160f, 620f)
                lineTo(160f, 280f)
                lineTo(220f, 280f)
                lineTo(220f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 280f)
                lineTo(440f, 280f)
                lineTo(440f, 620f)
                quadTo(440f, 644f, 422f, 662f)
                quadTo(404f, 680f, 380f, 680f)
                lineTo(220f, 680f)
                close()
                moveTo(580f, 680f)
                quadTo(556f, 680f, 538f, 662f)
                quadTo(520f, 644f, 520f, 620f)
                lineTo(520f, 580f)
                lineTo(580f, 580f)
                lineTo(580f, 620f)
                lineTo(740f, 620f)
                lineTo(740f, 510f)
                lineTo(580f, 510f)
                quadTo(556f, 510f, 538f, 492f)
                quadTo(520f, 474f, 520f, 450f)
                lineTo(520f, 340f)
                quadTo(520f, 316f, 538f, 298f)
                quadTo(556f, 280f, 580f, 280f)
                lineTo(740f, 280f)
                quadTo(764f, 280f, 782f, 298f)
                quadTo(800f, 316f, 800f, 340f)
                lineTo(800f, 380f)
                lineTo(740f, 380f)
                lineTo(740f, 340f)
                lineTo(580f, 340f)
                lineTo(580f, 450f)
                lineTo(740f, 450f)
                quadTo(764f, 450f, 782f, 468f)
                quadTo(800f, 486f, 800f, 510f)
                lineTo(800f, 620f)
                quadTo(800f, 644f, 782f, 662f)
                quadTo(764f, 680f, 740f, 680f)
                lineTo(580f, 680f)
                close()
            }
        }.build()
        return _LanguageUs!!
    }

@Suppress("ObjectPropertyName")
private var _LanguageUs: ImageVector? = null
