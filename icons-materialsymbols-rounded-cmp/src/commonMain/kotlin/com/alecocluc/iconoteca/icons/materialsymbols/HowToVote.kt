package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HowToVote: ImageVector
    get() {
        if (_HowToVote != null) {
            return _HowToVote!!
        }
        _HowToVote = ImageVector.Builder(
            name = "HowToVote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 880f)
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 645f)
                quadTo(120f, 634.43f, 124f, 623.87f)
                quadTo(128f, 613.3f, 136f, 605f)
                lineTo(234f, 496f)
                quadTo(243f, 486f, 255.5f, 486f)
                quadTo(268f, 486f, 276.87f, 494.87f)
                quadTo(285f, 503f, 285.5f, 515.5f)
                quadTo(286f, 528f, 278f, 537f)
                lineTo(180f, 645f)
                lineTo(780f, 645f)
                lineTo(688f, 540f)
                quadTo(680f, 531f, 680.72f, 519.07f)
                quadTo(681.44f, 507.15f, 689.36f, 498.95f)
                quadTo(698f, 490f, 711f, 490f)
                quadTo(724f, 490f, 733f, 500f)
                lineTo(825f, 605f)
                quadTo(833f, 613f, 836.5f, 623.67f)
                quadTo(840f, 634.33f, 840f, 645f)
                lineTo(840f, 820f)
                quadTo(840f, 844f, 822f, 862f)
                quadTo(804f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 705f)
                lineTo(180f, 705f)
                lineTo(180f, 820f)
                close()
                moveTo(442f, 575f)
                lineTo(283f, 416f)
                quadTo(264f, 397f, 266f, 373.5f)
                quadTo(268f, 350f, 286f, 332f)
                lineTo(498f, 120f)
                quadTo(514.93f, 103.44f, 539.97f, 102.72f)
                quadTo(565f, 102f, 583f, 120f)
                lineTo(742f, 279f)
                quadTo(759f, 296f, 759.5f, 319.5f)
                quadTo(760f, 343f, 740f, 363f)
                lineTo(528f, 575f)
                quadTo(511f, 592f, 486f, 593f)
                quadTo(461f, 594f, 442f, 575f)
                close()
                moveTo(691f, 318f)
                lineTo(541f, 168f)
                lineTo(333f, 376f)
                lineTo(483f, 526f)
                lineTo(691f, 318f)
                close()
                moveTo(180f, 820f)
                lineTo(180f, 705f)
                lineTo(180f, 820f)
                close()
            }
        }.build()
        return _HowToVote!!
    }

@Suppress("ObjectPropertyName")
private var _HowToVote: ImageVector? = null
