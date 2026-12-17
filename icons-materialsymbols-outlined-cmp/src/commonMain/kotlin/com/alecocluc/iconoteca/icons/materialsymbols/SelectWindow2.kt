package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SelectWindow2: ImageVector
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
                moveTo(656f, 820f)
                lineTo(656f, 428f)
                lineTo(140f, 428f)
                lineTo(140f, 820f)
                lineTo(656f, 820f)
                close()
                moveTo(716f, 592f)
                lineTo(716f, 532f)
                lineTo(820f, 532f)
                lineTo(820f, 140f)
                lineTo(304f, 140f)
                lineTo(304f, 368f)
                lineTo(244f, 368f)
                lineTo(244f, 140f)
                quadTo(244f, 116f, 262f, 98f)
                quadTo(280f, 80f, 304f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 532f)
                quadTo(880f, 556f, 862f, 574f)
                quadTo(844f, 592f, 820f, 592f)
                lineTo(716f, 592f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 428f)
                quadTo(80f, 404f, 98f, 386f)
                quadTo(116f, 368f, 140f, 368f)
                lineTo(644f, 368f)
                quadTo(673.7f, 368f, 694.85f, 388.86f)
                quadTo(716f, 409.71f, 716f, 439f)
                lineTo(716f, 820f)
                quadTo(716f, 844f, 698f, 862f)
                quadTo(680f, 880f, 656f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(562f, 263f)
                close()
                moveTo(398f, 624f)
                close()
            }
        }.build()
        return _SelectWindow2!!
    }

@Suppress("ObjectPropertyName")
private var _SelectWindow2: ImageVector? = null
