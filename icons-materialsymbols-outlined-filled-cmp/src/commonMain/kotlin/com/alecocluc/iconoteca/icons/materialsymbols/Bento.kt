package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Bento: ImageVector
    get() {
        if (_Bento != null) {
            return _Bento!!
        }
        _Bento = ImageVector.Builder(
            name = "Bento",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(610f, 450f)
                lineTo(610f, 200f)
                lineTo(820f, 200f)
                quadTo(844f, 200f, 862f, 218f)
                quadTo(880f, 236f, 880f, 260f)
                lineTo(880f, 450f)
                lineTo(610f, 450f)
                close()
                moveTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 260f)
                quadTo(80f, 236f, 98f, 218f)
                quadTo(116f, 200f, 140f, 200f)
                lineTo(550f, 200f)
                lineTo(550f, 760f)
                lineTo(140f, 760f)
                close()
                moveTo(315f, 530f)
                quadTo(336f, 530f, 350.5f, 515f)
                quadTo(365f, 500f, 365f, 480f)
                quadTo(365f, 459f, 350.5f, 444.5f)
                quadTo(336f, 430f, 315f, 430f)
                quadTo(295f, 430f, 280f, 444.5f)
                quadTo(265f, 459f, 265f, 480f)
                quadTo(265f, 500f, 280f, 515f)
                quadTo(295f, 530f, 315f, 530f)
                close()
                moveTo(610f, 760f)
                lineTo(610f, 510f)
                lineTo(880f, 510f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(610f, 760f)
                close()
            }
        }.build()
        return _Bento!!
    }

@Suppress("ObjectPropertyName")
private var _Bento: ImageVector? = null
