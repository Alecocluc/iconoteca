package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SelectWindow2: ImageVector
    get() {
        if (_SelectWindow2 != null) {
            return _SelectWindow2!!
        }
        _SelectWindow2 = ImageVector.Builder(
            name = "SelectWindow2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 592f)
                lineTo(820f, 358f)
                quadTo(820f, 320f, 794f, 294f)
                quadTo(768f, 268f, 730f, 268f)
                lineTo(244f, 268f)
                lineTo(244f, 140f)
                quadTo(244f, 116f, 262f, 98f)
                quadTo(280f, 80f, 304f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 532f)
                quadTo(880f, 556f, 862f, 574f)
                quadTo(844f, 592f, 820f, 592f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 388f)
                quadTo(80f, 364f, 98f, 346f)
                quadTo(116f, 328f, 140f, 328f)
                lineTo(688f, 328f)
                quadTo(718f, 328f, 739f, 349f)
                quadTo(760f, 370f, 760f, 399f)
                lineTo(760f, 820f)
                quadTo(760f, 844f, 742f, 862f)
                quadTo(724f, 880f, 700f, 880f)
                lineTo(140f, 880f)
                close()
            }
        }.build()
        return _SelectWindow2!!
    }

@Suppress("ObjectPropertyName")
private var _SelectWindow2: ImageVector? = null
