package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BooksMoviesAndMusic: ImageVector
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
                moveTo(180f, 880f)
                quadTo(155.25f, 880f, 137.63f, 862.37f)
                quadTo(120f, 844.75f, 120f, 820f)
                lineTo(120f, 269f)
                quadTo(120f, 250.33f, 130.8f, 235.03f)
                quadTo(141.6f, 219.72f, 160f, 213f)
                lineTo(501f, 90f)
                quadTo(530f, 79f, 555.5f, 96.93f)
                quadTo(581f, 114.87f, 581f, 147f)
                lineTo(581f, 217f)
                lineTo(614f, 217f)
                quadTo(638.75f, 217f, 656.38f, 234.62f)
                quadTo(674f, 252.25f, 674f, 277f)
                lineTo(674f, 395f)
                quadTo(674f, 407.75f, 665.32f, 416.37f)
                quadTo(656.65f, 425f, 643.82f, 425f)
                quadTo(631f, 425f, 622.5f, 416.37f)
                quadTo(614f, 407.75f, 614f, 395f)
                lineTo(614f, 277f)
                lineTo(180f, 277f)
                lineTo(180f, 820f)
                lineTo(432f, 820f)
                quadTo(444.75f, 820f, 453.38f, 828.68f)
                quadTo(462f, 837.35f, 462f, 850.18f)
                quadTo(462f, 863f, 453.38f, 871.5f)
                quadTo(444.75f, 880f, 432f, 880f)
                lineTo(180f, 880f)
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
                moveTo(651f, 758f)
                lineTo(752f, 693f)
                quadTo(759f, 688.5f, 759f, 680.25f)
                quadTo(759f, 672f, 752f, 667f)
                lineTo(651f, 602f)
                quadTo(643f, 597f, 635.5f, 601.3f)
                quadTo(628f, 605.61f, 628f, 615f)
                lineTo(628f, 745f)
                quadTo(628f, 754.39f, 635.5f, 758.7f)
                quadTo(643f, 763f, 651f, 758f)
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
