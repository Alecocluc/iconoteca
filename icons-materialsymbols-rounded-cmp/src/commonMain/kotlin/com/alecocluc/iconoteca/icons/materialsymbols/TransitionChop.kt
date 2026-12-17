package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TransitionChop: ImageVector
    get() {
        if (_TransitionChop != null) {
            return _TransitionChop!!
        }
        _TransitionChop = ImageVector.Builder(
            name = "TransitionChop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 684f)
                lineTo(635f, 555f)
                lineTo(549f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 684f)
                close()
                moveTo(163f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(611f, 220f)
                lineTo(694f, 541f)
                quadTo(700f, 565f, 687.56f, 586.48f)
                quadTo(675.12f, 607.97f, 651f, 614f)
                lineTo(163f, 740f)
                close()
                moveTo(140f, 220f)
                close()
            }
        }.build()
        return _TransitionChop!!
    }

@Suppress("ObjectPropertyName")
private var _TransitionChop: ImageVector? = null
