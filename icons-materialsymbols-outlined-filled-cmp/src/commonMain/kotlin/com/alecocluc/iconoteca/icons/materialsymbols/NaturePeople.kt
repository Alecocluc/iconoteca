package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NaturePeople: ImageVector
    get() {
        if (_NaturePeople != null) {
            return _NaturePeople!!
        }
        _NaturePeople = ImageVector.Builder(
            name = "NaturePeople",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(163f, 476f)
                quadTo(146f, 476f, 133f, 463f)
                quadTo(120f, 450f, 120f, 433f)
                quadTo(120f, 416f, 133f, 403f)
                quadTo(146f, 390f, 163f, 390f)
                quadTo(180f, 390f, 193f, 403f)
                quadTo(206f, 416f, 206f, 433f)
                quadTo(206f, 450f, 193f, 463f)
                quadTo(180f, 476f, 163f, 476f)
                close()
                moveTo(120f, 880f)
                lineTo(120f, 694f)
                lineTo(80f, 694f)
                lineTo(80f, 529f)
                quadTo(80f, 517f, 89.5f, 509.5f)
                quadTo(99f, 502f, 113f, 502f)
                lineTo(213f, 502f)
                quadTo(227f, 502f, 236.5f, 509.5f)
                quadTo(246f, 517f, 246f, 529f)
                lineTo(246f, 694f)
                lineTo(207f, 694f)
                lineTo(207f, 820f)
                lineTo(575f, 820f)
                lineTo(575f, 577f)
                lineTo(494f, 577f)
                quadTo(429f, 577f, 383f, 533f)
                quadTo(337f, 489f, 337f, 426f)
                quadTo(337f, 380f, 364.5f, 338f)
                quadTo(392f, 296f, 442f, 279f)
                quadTo(449f, 209f, 497f, 164.5f)
                quadTo(545f, 120f, 608f, 120f)
                quadTo(672f, 120f, 719.5f, 164.5f)
                quadTo(767f, 209f, 775f, 279f)
                quadTo(825f, 296f, 852.5f, 338f)
                quadTo(880f, 380f, 880f, 426f)
                quadTo(880f, 489f, 833.5f, 533f)
                quadTo(787f, 577f, 722f, 577f)
                lineTo(635f, 577f)
                lineTo(635f, 820f)
                lineTo(846f, 820f)
                lineTo(846f, 880f)
                lineTo(120f, 880f)
                close()
            }
        }.build()
        return _NaturePeople!!
    }

@Suppress("ObjectPropertyName")
private var _NaturePeople: ImageVector? = null
