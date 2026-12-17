package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Description: ImageVector
    get() {
        if (_Description != null) {
            return _Description!!
        }
        _Description = ImageVector.Builder(
            name = "Description",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(349f, 710f)
                lineTo(611f, 710f)
                quadTo(624f, 710f, 632.5f, 701.5f)
                quadTo(641f, 693f, 641f, 680f)
                quadTo(641f, 667f, 632.5f, 658.5f)
                quadTo(624f, 650f, 611f, 650f)
                lineTo(349f, 650f)
                quadTo(336f, 650f, 327.5f, 658.5f)
                quadTo(319f, 667f, 319f, 680f)
                quadTo(319f, 693f, 327.5f, 701.5f)
                quadTo(336f, 710f, 349f, 710f)
                close()
                moveTo(349f, 540f)
                lineTo(611f, 540f)
                quadTo(624f, 540f, 632.5f, 531.5f)
                quadTo(641f, 523f, 641f, 510f)
                quadTo(641f, 497f, 632.5f, 488.5f)
                quadTo(624f, 480f, 611f, 480f)
                lineTo(349f, 480f)
                quadTo(336f, 480f, 327.5f, 488.5f)
                quadTo(319f, 497f, 319f, 510f)
                quadTo(319f, 523f, 327.5f, 531.5f)
                quadTo(336f, 540f, 349f, 540f)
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
            }
        }.build()
        return _Description!!
    }

@Suppress("ObjectPropertyName")
private var _Description: ImageVector? = null
