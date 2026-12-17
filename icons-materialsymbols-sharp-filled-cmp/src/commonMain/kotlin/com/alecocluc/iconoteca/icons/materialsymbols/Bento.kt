package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Bento: ImageVector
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
                lineTo(880f, 450f)
                lineTo(880f, 200f)
                lineTo(610f, 200f)
                lineTo(610f, 450f)
                close()
                moveTo(80f, 760f)
                lineTo(550f, 760f)
                lineTo(550f, 200f)
                lineTo(80f, 200f)
                lineTo(80f, 760f)
                close()
                moveTo(315f, 530f)
                quadTo(295f, 530f, 280f, 515f)
                quadTo(265f, 500f, 265f, 479.5f)
                quadTo(265f, 459f, 280f, 444.5f)
                quadTo(295f, 430f, 315.5f, 430f)
                quadTo(336f, 430f, 350.5f, 444.58f)
                quadTo(365f, 459.17f, 365f, 480f)
                quadTo(365f, 500f, 350.42f, 515f)
                quadTo(335.83f, 530f, 315f, 530f)
                close()
                moveTo(610f, 760f)
                lineTo(880f, 760f)
                lineTo(880f, 510f)
                lineTo(610f, 510f)
                lineTo(610f, 760f)
                close()
            }
        }.build()
        return _Bento!!
    }

@Suppress("ObjectPropertyName")
private var _Bento: ImageVector? = null
