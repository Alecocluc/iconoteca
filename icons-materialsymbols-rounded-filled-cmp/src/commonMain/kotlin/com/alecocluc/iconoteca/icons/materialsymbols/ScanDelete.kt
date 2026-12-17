package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ScanDelete: ImageVector
    get() {
        if (_ScanDelete != null) {
            return _ScanDelete!!
        }
        _ScanDelete = ImageVector.Builder(
            name = "ScanDelete",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(611f, 326f)
                lineTo(740f, 326f)
                lineTo(551f, 140f)
                lineTo(551f, 266f)
                quadTo(551f, 291f, 568.5f, 308.5f)
                quadTo(586f, 326f, 611f, 326f)
                close()
                moveTo(720f, 763f)
                lineTo(657f, 825f)
                quadTo(648f, 833f, 636f, 833.5f)
                quadTo(624f, 834f, 615f, 825f)
                quadTo(606f, 816f, 606f, 804f)
                quadTo(606f, 792f, 615f, 783f)
                lineTo(678f, 720f)
                lineTo(615f, 657f)
                quadTo(606f, 648f, 606f, 636f)
                quadTo(606f, 624f, 615f, 615f)
                quadTo(624f, 606f, 636f, 606f)
                quadTo(648f, 606f, 657f, 615f)
                lineTo(720f, 678f)
                lineTo(783f, 615f)
                quadTo(792f, 606f, 804f, 606f)
                quadTo(816f, 606f, 825f, 615f)
                quadTo(834f, 624f, 833.5f, 636f)
                quadTo(833f, 648f, 825f, 657f)
                lineTo(763f, 720f)
                lineTo(825f, 783f)
                quadTo(833f, 792f, 833.5f, 804f)
                quadTo(834f, 816f, 825f, 825f)
                quadTo(816f, 834f, 804f, 833.5f)
                quadTo(792f, 833f, 783f, 825f)
                lineTo(720f, 763f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(556f, 80f)
                quadTo(568f, 80f, 579.5f, 85f)
                quadTo(591f, 90f, 599f, 98f)
                lineTo(782f, 281f)
                quadTo(790f, 289f, 795f, 300.5f)
                quadTo(800f, 312f, 800f, 324f)
                lineTo(800f, 501f)
                quadTo(800f, 510f, 792.5f, 515.5f)
                quadTo(785f, 521f, 776f, 518f)
                quadTo(722f, 503f, 667f, 516.5f)
                quadTo(612f, 530f, 571f, 571f)
                quadTo(542f, 600f, 526f, 637.5f)
                quadTo(510f, 675f, 510f, 719f)
                quadTo(510f, 754f, 521.5f, 786.5f)
                quadTo(533f, 819f, 553f, 846f)
                quadTo(561f, 857f, 555.5f, 868.5f)
                quadTo(550f, 880f, 538f, 880f)
                lineTo(220f, 880f)
                close()
            }
        }.build()
        return _ScanDelete!!
    }

@Suppress("ObjectPropertyName")
private var _ScanDelete: ImageVector? = null
