package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RestorePage: ImageVector
    get() {
        if (_RestorePage != null) {
            return _RestorePage!!
        }
        _RestorePage = ImageVector.Builder(
            name = "RestorePage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(482f, 709f)
                quadTo(560f, 709f, 614f, 655f)
                quadTo(668f, 601f, 668f, 523f)
                quadTo(668f, 445f, 614f, 391f)
                quadTo(560f, 337f, 482f, 337f)
                quadTo(437f, 337f, 400f, 356f)
                quadTo(363f, 375f, 339f, 401f)
                lineTo(339f, 332f)
                lineTo(294f, 332f)
                lineTo(294f, 484f)
                lineTo(448f, 484f)
                lineTo(448f, 439f)
                lineTo(373f, 439f)
                quadTo(389f, 416f, 419.5f, 401.5f)
                quadTo(450f, 387f, 482f, 387f)
                quadTo(542f, 387f, 580f, 425f)
                quadTo(618f, 463f, 618f, 523f)
                quadTo(618f, 583f, 580f, 621.5f)
                quadTo(542f, 660f, 482.4f, 660f)
                quadTo(433.84f, 660f, 397.42f, 634f)
                quadTo(361f, 608f, 347f, 567f)
                lineTo(296f, 567f)
                quadTo(314f, 632f, 364f, 670.5f)
                quadTo(414f, 709f, 482f, 709f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(561f, 80f)
                lineTo(800f, 319f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 346f)
                lineTo(534f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _RestorePage!!
    }

@Suppress("ObjectPropertyName")
private var _RestorePage: ImageVector? = null
