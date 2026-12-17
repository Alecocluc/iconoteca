package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.QuickPhrases: ImageVector
    get() {
        if (_QuickPhrases != null) {
            return _QuickPhrases!!
        }
        _QuickPhrases = ImageVector.Builder(
            name = "QuickPhrases",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 858f)
                quadTo(359f, 858f, 349.5f, 850f)
                quadTo(340f, 842f, 340f, 828f)
                lineTo(340f, 679f)
                lineTo(330f, 679f)
                quadTo(224f, 679f, 152f, 602.5f)
                quadTo(80f, 526f, 80f, 420f)
                quadTo(80f, 311f, 155.5f, 235.5f)
                quadTo(231f, 160f, 340f, 160f)
                lineTo(393f, 160f)
                lineTo(337f, 103f)
                quadTo(329f, 94f, 328.5f, 82f)
                quadTo(328f, 70f, 337f, 61f)
                quadTo(346f, 52f, 358f, 52f)
                quadTo(370f, 52f, 379f, 61f)
                lineTo(487f, 169f)
                quadTo(492f, 174f, 494f, 179f)
                quadTo(496f, 184f, 496f, 190f)
                quadTo(496f, 196f, 494f, 201f)
                quadTo(492f, 206f, 487f, 211f)
                lineTo(379f, 319f)
                quadTo(370f, 328f, 358f, 328f)
                quadTo(346f, 328f, 337f, 319f)
                quadTo(328f, 310f, 328.5f, 298f)
                quadTo(329f, 286f, 337f, 277f)
                lineTo(393f, 220f)
                lineTo(340f, 220f)
                quadTo(257f, 220f, 198.5f, 278.5f)
                quadTo(140f, 337f, 140f, 420f)
                quadTo(140f, 502f, 194.5f, 561f)
                quadTo(249f, 620f, 330f, 620f)
                lineTo(400f, 620f)
                lineTo(400f, 755f)
                lineTo(536f, 620f)
                lineTo(621f, 620f)
                quadTo(704f, 620f, 762f, 561.5f)
                quadTo(820f, 503f, 820f, 419f)
                quadTo(820f, 336f, 761.5f, 278f)
                quadTo(703f, 220f, 620f, 220f)
                quadTo(607f, 220f, 598.5f, 211.5f)
                quadTo(590f, 203f, 590f, 190f)
                quadTo(590f, 177f, 598.5f, 168.5f)
                quadTo(607f, 160f, 620f, 160f)
                quadTo(728f, 160f, 804f, 235.5f)
                quadTo(880f, 311f, 880f, 419f)
                quadTo(880f, 528f, 804.5f, 604f)
                quadTo(729f, 680f, 621f, 680f)
                lineTo(561f, 680f)
                lineTo(391f, 849f)
                quadTo(386f, 854f, 380.5f, 856f)
                quadTo(375f, 858f, 370f, 858f)
                close()
            }
        }.build()
        return _QuickPhrases!!
    }

@Suppress("ObjectPropertyName")
private var _QuickPhrases: ImageVector? = null
