package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LanguageUsColemak: ImageVector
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
                moveTo(220f, 680f)
                quadTo(196f, 680f, 178f, 662f)
                quadTo(160f, 644f, 160f, 620f)
                lineTo(160f, 340f)
                quadTo(160f, 316f, 178f, 298f)
                quadTo(196f, 280f, 220f, 280f)
                lineTo(390f, 280f)
                quadTo(402.75f, 280f, 411.38f, 288.68f)
                quadTo(420f, 297.35f, 420f, 310.18f)
                quadTo(420f, 323f, 411.38f, 331.5f)
                quadTo(402.75f, 340f, 390f, 340f)
                lineTo(220f, 340f)
                lineTo(220f, 620f)
                lineTo(390f, 620f)
                quadTo(402.75f, 620f, 411.38f, 628.68f)
                quadTo(420f, 637.35f, 420f, 650.18f)
                quadTo(420f, 663f, 411.38f, 671.5f)
                quadTo(402.75f, 680f, 390f, 680f)
                lineTo(220f, 680f)
                close()
                moveTo(570f, 680f)
                quadTo(546f, 680f, 528f, 662f)
                quadTo(510f, 644f, 510f, 620f)
                lineTo(510f, 340f)
                quadTo(510f, 316f, 528f, 298f)
                quadTo(546f, 280f, 570f, 280f)
                lineTo(740f, 280f)
                quadTo(764f, 280f, 782f, 298f)
                quadTo(800f, 316f, 800f, 340f)
                lineTo(800f, 620f)
                quadTo(800f, 644f, 782f, 662f)
                quadTo(764f, 680f, 740f, 680f)
                lineTo(570f, 680f)
                close()
            }
        }.build()
        return _LanguageUsColemak!!
    }

@Suppress("ObjectPropertyName")
private var _LanguageUsColemak: ImageVector? = null
