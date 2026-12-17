package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Topic: ImageVector
    get() {
        if (_Topic != null) {
            return _Topic!!
        }
        _Topic = ImageVector.Builder(
            name = "Topic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(396f, 160f)
                quadTo(408f, 160f, 419.5f, 165f)
                quadTo(431f, 170f, 439f, 178f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 740f)
                quadTo(880f, 763f, 861.5f, 781.5f)
                quadTo(843f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(280f, 620f)
                lineTo(520f, 620f)
                quadTo(533f, 620f, 541.5f, 611.5f)
                quadTo(550f, 603f, 550f, 590f)
                quadTo(550f, 577f, 541.5f, 568.5f)
                quadTo(533f, 560f, 520f, 560f)
                lineTo(280f, 560f)
                quadTo(267f, 560f, 258.5f, 568.5f)
                quadTo(250f, 577f, 250f, 590f)
                quadTo(250f, 603f, 258.5f, 611.5f)
                quadTo(267f, 620f, 280f, 620f)
                close()
                moveTo(280f, 460f)
                lineTo(680f, 460f)
                quadTo(693f, 460f, 701.5f, 451.5f)
                quadTo(710f, 443f, 710f, 430f)
                quadTo(710f, 417f, 701.5f, 408.5f)
                quadTo(693f, 400f, 680f, 400f)
                lineTo(280f, 400f)
                quadTo(267f, 400f, 258.5f, 408.5f)
                quadTo(250f, 417f, 250f, 430f)
                quadTo(250f, 443f, 258.5f, 451.5f)
                quadTo(267f, 460f, 280f, 460f)
                close()
            }
        }.build()
        return _Topic!!
    }

@Suppress("ObjectPropertyName")
private var _Topic: ImageVector? = null
