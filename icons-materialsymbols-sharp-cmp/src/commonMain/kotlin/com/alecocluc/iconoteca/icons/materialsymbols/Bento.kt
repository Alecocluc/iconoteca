package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Bento: ImageVector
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
                moveTo(80f, 760f)
                lineTo(80f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(550f, 450f)
                lineTo(820f, 450f)
                lineTo(820f, 260f)
                lineTo(550f, 260f)
                lineTo(550f, 450f)
                close()
                moveTo(140f, 700f)
                lineTo(490f, 700f)
                lineTo(490f, 260f)
                lineTo(140f, 260f)
                lineTo(140f, 700f)
                close()
                moveTo(320f, 530f)
                quadTo(300f, 530f, 285f, 515f)
                quadTo(270f, 500f, 270f, 479.5f)
                quadTo(270f, 459f, 285f, 444.5f)
                quadTo(300f, 430f, 320.5f, 430f)
                quadTo(341f, 430f, 355.5f, 444.58f)
                quadTo(370f, 459.17f, 370f, 480f)
                quadTo(370f, 500f, 355.42f, 515f)
                quadTo(340.83f, 530f, 320f, 530f)
                close()
                moveTo(550f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 510f)
                lineTo(550f, 510f)
                lineTo(550f, 700f)
                close()
            }
        }.build()
        return _Bento!!
    }

@Suppress("ObjectPropertyName")
private var _Bento: ImageVector? = null
