package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatTextdirectionLToR: ImageVector
    get() {
        if (_FormatTextdirectionLToR != null) {
            return _FormatTextdirectionLToR!!
        }
        _FormatTextdirectionLToR = ImageVector.Builder(
            name = "FormatTextdirectionLToR",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(390f, 600f)
                lineTo(390f, 380f)
                quadTo(324f, 380f, 277f, 337f)
                quadTo(230f, 294f, 230f, 230f)
                quadTo(230f, 167f, 273.5f, 123.5f)
                quadTo(317f, 80f, 380f, 80f)
                lineTo(660f, 80f)
                lineTo(660f, 140f)
                lineTo(570f, 140f)
                lineTo(570f, 600f)
                lineTo(510f, 600f)
                lineTo(510f, 140f)
                lineTo(450f, 140f)
                lineTo(450f, 600f)
                lineTo(390f, 600f)
                close()
                moveTo(694f, 880f)
                lineTo(652f, 838f)
                lineTo(726f, 764f)
                lineTo(120f, 764f)
                lineTo(120f, 704f)
                lineTo(726f, 704f)
                lineTo(652f, 630f)
                lineTo(694f, 588f)
                lineTo(840f, 734f)
                lineTo(694f, 880f)
                close()
            }
        }.build()
        return _FormatTextdirectionLToR!!
    }

@Suppress("ObjectPropertyName")
private var _FormatTextdirectionLToR: ImageVector? = null
