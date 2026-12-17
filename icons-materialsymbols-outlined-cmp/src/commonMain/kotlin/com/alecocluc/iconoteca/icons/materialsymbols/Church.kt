package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Church: ImageVector
    get() {
        if (_Church != null) {
            return _Church!!
        }
        _Church = ImageVector.Builder(
            name = "Church",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 571f)
                lineTo(245f, 498f)
                lineTo(245f, 367f)
                lineTo(450f, 262f)
                lineTo(450f, 180f)
                lineTo(370f, 180f)
                lineTo(370f, 120f)
                lineTo(450f, 120f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 120f)
                lineTo(590f, 120f)
                lineTo(590f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 262f)
                lineTo(715f, 367f)
                lineTo(715f, 498f)
                lineTo(880f, 571f)
                lineTo(880f, 880f)
                lineTo(530f, 880f)
                lineTo(530f, 720f)
                quadTo(530f, 698.75f, 515.68f, 684.37f)
                quadTo(501.35f, 670f, 480.18f, 670f)
                quadTo(459f, 670f, 444.5f, 684.37f)
                quadTo(430f, 698.75f, 430f, 720f)
                lineTo(430f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(370f, 820f)
                lineTo(370f, 718f)
                quadTo(370f, 672f, 402.12f, 639f)
                quadTo(434.24f, 606f, 480.12f, 606f)
                quadTo(526f, 606f, 558f, 639f)
                quadTo(590f, 672f, 590f, 718f)
                lineTo(590f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 606f)
                lineTo(655f, 533f)
                lineTo(655f, 400f)
                lineTo(480f, 309f)
                lineTo(305f, 400f)
                lineTo(305f, 533f)
                lineTo(140f, 606f)
                lineTo(140f, 820f)
                close()
                moveTo(519f, 518.94f)
                quadTo(535f, 502.88f, 535f, 479.94f)
                quadTo(535f, 457f, 518.94f, 441f)
                quadTo(502.88f, 425f, 479.94f, 425f)
                quadTo(457f, 425f, 441f, 441.06f)
                quadTo(425f, 457.12f, 425f, 480.06f)
                quadTo(425f, 503f, 441.06f, 519f)
                quadTo(457.12f, 535f, 480.06f, 535f)
                quadTo(503f, 535f, 519f, 518.94f)
                close()
                moveTo(480f, 564f)
                close()
            }
        }.build()
        return _Church!!
    }

@Suppress("ObjectPropertyName")
private var _Church: ImageVector? = null
