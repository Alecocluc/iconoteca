package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatParagraph: ImageVector
    get() {
        if (_FormatParagraph != null) {
            return _FormatParagraph!!
        }
        _FormatParagraph = ImageVector.Builder(
            name = "FormatParagraph",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 800f)
                lineTo(370f, 540f)
                lineTo(350f, 540f)
                quadTo(271.15f, 540f, 215.57f, 484.39f)
                quadTo(160f, 428.79f, 160f, 349.89f)
                quadTo(160f, 271f, 215.57f, 215.5f)
                quadTo(271.15f, 160f, 350f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 220f)
                lineTo(630f, 220f)
                lineTo(630f, 800f)
                lineTo(570f, 800f)
                lineTo(570f, 220f)
                lineTo(430f, 220f)
                lineTo(430f, 800f)
                lineTo(370f, 800f)
                close()
            }
        }.build()
        return _FormatParagraph!!
    }

@Suppress("ObjectPropertyName")
private var _FormatParagraph: ImageVector? = null
