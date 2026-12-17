package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Plagiarism: ImageVector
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
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 296f)
                quadTo(551f, 309f, 559.5f, 317.5f)
                quadTo(568f, 326f, 581f, 326f)
                lineTo(740f, 326f)
                lineTo(551f, 140f)
                lineTo(551f, 296f)
                close()
                moveTo(448f, 666f)
                quadTo(468f, 666f, 488.5f, 660.5f)
                quadTo(509f, 655f, 528f, 643f)
                lineTo(618f, 733f)
                quadTo(626f, 741f, 638f, 741f)
                quadTo(650f, 741f, 658f, 733f)
                quadTo(666f, 725f, 666f, 713f)
                quadTo(666f, 701f, 658f, 693f)
                lineTo(567f, 602f)
                quadTo(578f, 585f, 582.5f, 566f)
                quadTo(587f, 547f, 587f, 527f)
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
            }
        }.build()
        return _Plagiarism!!
    }

@Suppress("ObjectPropertyName")
private var _Plagiarism: ImageVector? = null
