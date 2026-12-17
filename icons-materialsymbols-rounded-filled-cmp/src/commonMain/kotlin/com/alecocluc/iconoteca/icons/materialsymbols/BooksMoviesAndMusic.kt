package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BooksMoviesAndMusic: ImageVector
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
                lineTo(674f, 425f)
                quadTo(571f, 430f, 500.5f, 503.5f)
                quadTo(430f, 577f, 430f, 680f)
                quadTo(430f, 737.71f, 454.5f, 790.35f)
                quadTo(479f, 843f, 524f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(334f, 217f)
                lineTo(521f, 217f)
                lineTo(521f, 144f)
                lineTo(334f, 217f)
                close()
                moveTo(547f, 817.95f)
                quadTo(490f, 760.89f, 490f, 679.95f)
                quadTo(490f, 599f, 547.05f, 542f)
                quadTo(604.11f, 485f, 685.05f, 485f)
                quadTo(766f, 485f, 823f, 542.05f)
                quadTo(880f, 599.11f, 880f, 680.05f)
                quadTo(880f, 761f, 822.95f, 818f)
                quadTo(765.89f, 875f, 684.95f, 875f)
                quadTo(604f, 875f, 547f, 817.95f)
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
            }
        }.build()
        return _BooksMoviesAndMusic!!
    }

@Suppress("ObjectPropertyName")
private var _BooksMoviesAndMusic: ImageVector? = null
