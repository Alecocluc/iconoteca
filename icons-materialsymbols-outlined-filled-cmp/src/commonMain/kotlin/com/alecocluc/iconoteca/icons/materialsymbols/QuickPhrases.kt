package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.QuickPhrases: ImageVector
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
                moveTo(340f, 900f)
                lineTo(340f, 679f)
                lineTo(330f, 679f)
                quadTo(224f, 679f, 152f, 602.5f)
                quadTo(80f, 526f, 80f, 420f)
                quadTo(80f, 311f, 155.5f, 235.5f)
                quadTo(231f, 160f, 340f, 160f)
                lineTo(393f, 160f)
                lineTo(316f, 82f)
                lineTo(358f, 40f)
                lineTo(508f, 190f)
                lineTo(358f, 340f)
                lineTo(316f, 298f)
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
                lineTo(567f, 220f)
                lineTo(567f, 160f)
                lineTo(620f, 160f)
                quadTo(728f, 160f, 804f, 235.5f)
                quadTo(880f, 311f, 880f, 419f)
                quadTo(880f, 528f, 804.5f, 604f)
                quadTo(729f, 680f, 621f, 680f)
                lineTo(561f, 680f)
                lineTo(340f, 900f)
                close()
            }
        }.build()
        return _QuickPhrases!!
    }

@Suppress("ObjectPropertyName")
private var _QuickPhrases: ImageVector? = null
