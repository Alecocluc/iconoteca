package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatPaint: ImageVector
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
                quadTo(413f, 880f, 395f, 862.5f)
                quadTo(377f, 845f, 377f, 820f)
                lineTo(377f, 620f)
                lineTo(220f, 620f)
                quadTo(196f, 620f, 178f, 602f)
                quadTo(160f, 584f, 160f, 560f)
                lineTo(160f, 257f)
                quadTo(160f, 202f, 199.5f, 161f)
                quadTo(239f, 120f, 295f, 120f)
                lineTo(770f, 120f)
                quadTo(783f, 120f, 791.5f, 128.5f)
                quadTo(800f, 137f, 800f, 150f)
                lineTo(800f, 560f)
                quadTo(800f, 584f, 782f, 602f)
                quadTo(764f, 620f, 740f, 620f)
                lineTo(583f, 620f)
                lineTo(583f, 820f)
                quadTo(583f, 845f, 565f, 862.5f)
                quadTo(547f, 880f, 523f, 880f)
                lineTo(437f, 880f)
                close()
                moveTo(220f, 406f)
                lineTo(740f, 406f)
                lineTo(740f, 180f)
                lineTo(684f, 180f)
                lineTo(684f, 321f)
                quadTo(684f, 334f, 675.5f, 342.5f)
                quadTo(667f, 351f, 654f, 351f)
                quadTo(641f, 351f, 632.5f, 342.5f)
                quadTo(624f, 334f, 624f, 321f)
                lineTo(624f, 180f)
                lineTo(553f, 180f)
                lineTo(553f, 235f)
                quadTo(553f, 248f, 544.5f, 256.5f)
                quadTo(536f, 265f, 523f, 265f)
                quadTo(510f, 265f, 501.5f, 256.5f)
                quadTo(493f, 248f, 493f, 235f)
                lineTo(493f, 180f)
                lineTo(295f, 180f)
                quadTo(263f, 180f, 241.5f, 203f)
                quadTo(220f, 226f, 220f, 257f)
                lineTo(220f, 406f)
                close()
            }
        }.build()
        return _FormatPaint!!
    }

@Suppress("ObjectPropertyName")
private var _FormatPaint: ImageVector? = null
