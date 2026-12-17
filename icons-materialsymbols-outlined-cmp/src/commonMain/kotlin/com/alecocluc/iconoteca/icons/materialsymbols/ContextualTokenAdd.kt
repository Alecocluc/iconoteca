package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ContextualTokenAdd: ImageVector
    get() {
        if (_ContextualTokenAdd != null) {
            return _ContextualTokenAdd!!
        }
        _ContextualTokenAdd = ImageVector.Builder(
            name = "ContextualTokenAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(600f, 160f)
                lineTo(600f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 393f)
                lineTo(880f, 393f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                close()
                moveTo(244f, 635f)
                lineTo(510f, 635f)
                lineTo(510f, 533f)
                lineTo(244f, 533f)
                lineTo(244f, 635f)
                close()
                moveTo(244f, 428f)
                lineTo(510f, 428f)
                lineTo(510f, 326f)
                lineTo(244f, 326f)
                lineTo(244f, 428f)
                close()
                moveTo(614f, 635f)
                lineTo(716f, 635f)
                lineTo(716f, 393f)
                lineTo(614f, 393f)
                lineTo(614f, 635f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(740f, 340f)
                lineTo(740f, 260f)
                lineTo(660f, 260f)
                lineTo(660f, 200f)
                lineTo(740f, 200f)
                lineTo(740f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 260f)
                lineTo(800f, 260f)
                lineTo(800f, 340f)
                lineTo(740f, 340f)
                close()
            }
        }.build()
        return _ContextualTokenAdd!!
    }

@Suppress("ObjectPropertyName")
private var _ContextualTokenAdd: ImageVector? = null
