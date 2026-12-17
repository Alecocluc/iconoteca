package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FormatPaint: ImageVector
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
                moveTo(437f, 880f)
                quadTo(413f, 880f, 395f, 862.37f)
                quadTo(377f, 844.75f, 377f, 820f)
                lineTo(377f, 620f)
                lineTo(220f, 620f)
                quadTo(196f, 620f, 178f, 602f)
                quadTo(160f, 584f, 160f, 560f)
                lineTo(160f, 257f)
                quadTo(160f, 202f, 199.66f, 161f)
                quadTo(239.31f, 120f, 295f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 560f)
                quadTo(800f, 584f, 782f, 602f)
                quadTo(764f, 620f, 740f, 620f)
                lineTo(583f, 620f)
                lineTo(583f, 820f)
                quadTo(583f, 844.75f, 565f, 862.37f)
                quadTo(547f, 880f, 523f, 880f)
                lineTo(437f, 880f)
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
