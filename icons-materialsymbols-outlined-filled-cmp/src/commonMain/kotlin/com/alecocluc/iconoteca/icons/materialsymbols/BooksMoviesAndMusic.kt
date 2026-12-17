package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BooksMoviesAndMusic: ImageVector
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
                quadTo(143f, 880f, 131.5f, 868.21f)
                quadTo(120f, 856.43f, 120f, 839f)
                lineTo(120f, 258.49f)
                quadTo(120f, 243.93f, 127f, 231.96f)
                quadTo(134f, 220f, 148f, 217f)
                lineTo(529f, 80f)
                quadTo(548.26f, 72f, 564.63f, 78.5f)
                quadTo(581f, 85f, 581f, 102f)
                lineTo(581f, 217f)
                lineTo(635f, 217f)
                quadTo(651.58f, 217f, 662.79f, 228.5f)
                quadTo(674f, 240f, 674f, 257f)
                lineTo(674f, 425f)
                quadTo(571f, 430f, 500.5f, 503.5f)
                quadTo(430f, 577f, 430f, 680f)
                quadTo(430f, 737.71f, 454.5f, 790.35f)
                quadTo(479f, 843f, 524f, 880f)
                lineTo(160f, 880f)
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
                moveTo(628f, 773f)
                lineTo(771f, 680f)
                lineTo(628f, 587f)
                lineTo(628f, 773f)
                close()
            }
        }.build()
        return _BooksMoviesAndMusic!!
    }

@Suppress("ObjectPropertyName")
private var _BooksMoviesAndMusic: ImageVector? = null
