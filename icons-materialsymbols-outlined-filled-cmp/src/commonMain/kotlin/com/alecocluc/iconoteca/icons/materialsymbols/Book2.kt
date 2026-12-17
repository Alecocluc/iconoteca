package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Book2: ImageVector
    get() {
        if (_Book2 != null) {
            return _Book2!!
        }
        _Book2 = ImageVector.Builder(
            name = "Book2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 880f)
                quadTo(236f, 880f, 198f, 842f)
                quadTo(160f, 804f, 160f, 750f)
                lineTo(160f, 210f)
                quadTo(160f, 156f, 198f, 118f)
                quadTo(236f, 80f, 290f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 680f)
                quadTo(774f, 680f, 757f, 701f)
                quadTo(740f, 722f, 740f, 750f)
                quadTo(740f, 778f, 757f, 799f)
                quadTo(774f, 820f, 800f, 820f)
                lineTo(800f, 880f)
                lineTo(290f, 880f)
                close()
                moveTo(320f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 140f)
                lineTo(320f, 140f)
                lineTo(320f, 620f)
                close()
                moveTo(290f, 820f)
                lineTo(699f, 820f)
                quadTo(690f, 805f, 685f, 787f)
                quadTo(680f, 769f, 680f, 750f)
                quadTo(680f, 730f, 685f, 712.5f)
                quadTo(690f, 695f, 700f, 680f)
                lineTo(290f, 680f)
                quadTo(261f, 680f, 240.5f, 700.5f)
                quadTo(220f, 721f, 220f, 750f)
                quadTo(220f, 779f, 240.5f, 799.5f)
                quadTo(261f, 820f, 290f, 820f)
                close()
            }
        }.build()
        return _Book2!!
    }

@Suppress("ObjectPropertyName")
private var _Book2: ImageVector? = null
