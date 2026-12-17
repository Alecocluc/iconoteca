package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BooksMoviesAndMusic: ImageVector
    get() {
        if (_BooksMoviesAndMusic != null) {
            return _BooksMoviesAndMusic!!
        }
        _BooksMoviesAndMusic = ImageVector.Builder(
            name = "BooksMoviesAndMusic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                quadTo(143f, 880f, 131.5f, 868.5f)
                quadTo(120f, 857f, 120f, 840f)
                lineTo(120f, 258f)
                quadTo(120f, 247f, 129f, 234f)
                quadTo(138f, 221f, 148f, 217f)
                lineTo(529f, 80f)
                quadTo(547f, 74f, 564f, 77f)
                quadTo(581f, 80f, 581f, 102f)
                lineTo(581f, 217f)
                lineTo(634f, 217f)
                quadTo(651f, 217f, 662.5f, 228.5f)
                quadTo(674f, 240f, 674f, 257f)
                lineTo(674f, 425f)
                lineTo(614f, 425f)
                lineTo(614f, 277f)
                lineTo(180f, 277f)
                lineTo(180f, 820f)
                lineTo(462f, 820f)
                lineTo(522f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(327f, 217f)
                lineTo(521f, 217f)
                lineTo(521f, 146f)
                lineTo(327f, 217f)
                close()
                moveTo(546f, 819f)
                quadTo(490f, 763f, 490f, 680f)
                quadTo(490f, 597f, 546f, 541f)
                quadTo(602f, 485f, 685f, 485f)
                quadTo(768f, 485f, 824f, 541f)
                quadTo(880f, 597f, 880f, 680f)
                quadTo(880f, 763f, 824f, 819f)
                quadTo(768f, 875f, 685f, 875f)
                quadTo(602f, 875f, 546f, 819f)
                close()
                moveTo(628f, 773f)
                lineTo(771f, 680f)
                lineTo(628f, 587f)
                lineTo(628f, 773f)
                close()
                moveTo(180f, 820f)
                lineTo(180f, 277f)
                lineTo(180f, 820f)
                close()
            }
        }.build()
        return _BooksMoviesAndMusic!!
    }

@Suppress("ObjectPropertyName")
private var _BooksMoviesAndMusic: ImageVector? = null
