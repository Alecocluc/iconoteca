package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Plagiarism: ImageVector
    get() {
        if (_Plagiarism != null) {
            return _Plagiarism!!
        }
        _Plagiarism = ImageVector.Builder(
            name = "Plagiarism",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 666f)
                quadTo(468f, 666f, 488.5f, 660.5f)
                quadTo(509f, 655f, 528f, 643f)
                lineTo(638f, 753f)
                lineTo(678f, 713f)
                lineTo(567f, 602f)
                quadTo(578f, 585f, 582.5f, 565.85f)
                quadTo(587f, 546.7f, 587f, 527f)
                quadTo(587f, 468f, 547f, 428f)
                quadTo(507f, 388f, 448f, 388f)
                quadTo(389f, 388f, 349f, 428f)
                quadTo(309f, 468f, 309f, 527f)
                quadTo(309f, 586f, 349f, 626f)
                quadTo(389f, 666f, 448f, 666f)
                close()
                moveTo(391.5f, 583.5f)
                quadTo(369f, 561f, 369f, 527f)
                quadTo(369f, 493f, 391.5f, 470.5f)
                quadTo(414f, 448f, 448f, 448f)
                quadTo(482f, 448f, 504.5f, 470.5f)
                quadTo(527f, 493f, 527f, 527f)
                quadTo(527f, 561f, 504.5f, 583.5f)
                quadTo(482f, 606f, 448f, 606f)
                quadTo(414f, 606f, 391.5f, 583.5f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 326f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(551f, 326f)
                close()
                moveTo(220f, 140f)
                lineTo(220f, 326f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _Plagiarism!!
    }

@Suppress("ObjectPropertyName")
private var _Plagiarism: ImageVector? = null
