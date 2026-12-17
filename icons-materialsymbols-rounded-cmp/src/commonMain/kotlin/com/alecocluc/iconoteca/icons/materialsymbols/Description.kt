package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Description: ImageVector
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
                quadTo(623.75f, 710f, 632.38f, 701.32f)
                quadTo(641f, 692.65f, 641f, 679.82f)
                quadTo(641f, 667f, 632.38f, 658.5f)
                quadTo(623.75f, 650f, 611f, 650f)
                lineTo(349f, 650f)
                quadTo(336.25f, 650f, 327.63f, 658.68f)
                quadTo(319f, 667.35f, 319f, 680.18f)
                quadTo(319f, 693f, 327.63f, 701.5f)
                quadTo(336.25f, 710f, 349f, 710f)
                close()
                moveTo(349f, 540f)
                lineTo(611f, 540f)
                quadTo(623.75f, 540f, 632.38f, 531.32f)
                quadTo(641f, 522.65f, 641f, 509.82f)
                quadTo(641f, 497f, 632.38f, 488.5f)
                quadTo(623.75f, 480f, 611f, 480f)
                lineTo(349f, 480f)
                quadTo(336.25f, 480f, 327.63f, 488.68f)
                quadTo(319f, 497.35f, 319f, 510.18f)
                quadTo(319f, 523f, 327.63f, 531.5f)
                quadTo(336.25f, 540f, 349f, 540f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(556f, 80f)
                quadTo(568.44f, 80f, 579.72f, 85f)
                quadTo(591f, 90f, 599f, 98f)
                lineTo(782f, 281f)
                quadTo(790f, 289f, 795f, 300.28f)
                quadTo(800f, 311.56f, 800f, 324f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 296f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(581f, 326f)
                quadTo(568.25f, 326f, 559.63f, 317.37f)
                quadTo(551f, 308.75f, 551f, 296f)
                close()
                moveTo(220f, 140f)
                lineTo(220f, 326f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _Description!!
    }

@Suppress("ObjectPropertyName")
private var _Description: ImageVector? = null
