package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FormatPaint: ImageVector
    get() {
        if (_FormatPaint != null) {
            return _FormatPaint!!
        }
        _FormatPaint = ImageVector.Builder(
            name = "FormatPaint",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(377f, 880f)
                lineTo(377f, 620f)
                lineTo(160f, 620f)
                lineTo(160f, 257f)
                quadTo(160f, 202f, 199.66f, 161f)
                quadTo(239.31f, 120f, 295f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 620f)
                lineTo(583f, 620f)
                lineTo(583f, 880f)
                lineTo(377f, 880f)
                close()
                moveTo(220f, 406f)
                lineTo(740f, 406f)
                lineTo(740f, 180f)
                lineTo(684f, 180f)
                lineTo(684f, 351f)
                lineTo(624f, 351f)
                lineTo(624f, 180f)
                lineTo(553f, 180f)
                lineTo(553f, 265f)
                lineTo(493f, 265f)
                lineTo(493f, 180f)
                lineTo(295f, 180f)
                quadTo(263f, 180f, 241.5f, 203f)
                quadTo(220f, 226f, 220f, 257f)
                lineTo(220f, 406f)
                close()
                moveTo(220f, 560f)
                lineTo(740f, 560f)
                lineTo(740f, 466f)
                lineTo(220f, 466f)
                lineTo(220f, 560f)
                close()
                moveTo(220f, 560f)
                lineTo(220f, 466f)
                lineTo(220f, 560f)
                close()
            }
        }.build()
        return _FormatPaint!!
    }

@Suppress("ObjectPropertyName")
private var _FormatPaint: ImageVector? = null
