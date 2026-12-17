package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatParagraph: ImageVector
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
                moveTo(398.5f, 791.37f)
                quadTo(390f, 782.75f, 390f, 770f)
                lineTo(390f, 540f)
                lineTo(350f, 540f)
                quadTo(271.15f, 540f, 215.57f, 484.39f)
                quadTo(160f, 428.79f, 160f, 349.89f)
                quadTo(160f, 271f, 215.57f, 215.5f)
                quadTo(271.15f, 160f, 350f, 160f)
                lineTo(690f, 160f)
                quadTo(702.75f, 160f, 711.38f, 168.68f)
                quadTo(720f, 177.35f, 720f, 190.18f)
                quadTo(720f, 203f, 711.38f, 211.5f)
                quadTo(702.75f, 220f, 690f, 220f)
                lineTo(610f, 220f)
                lineTo(610f, 770f)
                quadTo(610f, 782.75f, 601.32f, 791.37f)
                quadTo(592.65f, 800f, 579.82f, 800f)
                quadTo(567f, 800f, 558.5f, 791.37f)
                quadTo(550f, 782.75f, 550f, 770f)
                lineTo(550f, 220f)
                lineTo(450f, 220f)
                lineTo(450f, 770f)
                quadTo(450f, 782.75f, 441.32f, 791.37f)
                quadTo(432.65f, 800f, 419.82f, 800f)
                quadTo(407f, 800f, 398.5f, 791.37f)
                close()
            }
        }.build()
        return _FormatParagraph!!
    }

@Suppress("ObjectPropertyName")
private var _FormatParagraph: ImageVector? = null
