package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Book2: ImageVector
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
                lineTo(740f, 80f)
                quadTo(765f, 80f, 782.5f, 97.5f)
                quadTo(800f, 115f, 800f, 140f)
                lineTo(800f, 655f)
                quadTo(800f, 664f, 795f, 671.5f)
                quadTo(790f, 679f, 781f, 683f)
                quadTo(762f, 691f, 751f, 709f)
                quadTo(740f, 727f, 740f, 750f)
                quadTo(740f, 773f, 751f, 790.5f)
                quadTo(762f, 808f, 781f, 816f)
                quadTo(790f, 820f, 795f, 829f)
                quadTo(800f, 838f, 800f, 850f)
                quadTo(800f, 862f, 791.5f, 871f)
                quadTo(783f, 880f, 770f, 880f)
                lineTo(290f, 880f)
                close()
                moveTo(371.5f, 611.5f)
                quadTo(380f, 603f, 380f, 590f)
                lineTo(380f, 170f)
                quadTo(380f, 157f, 371.5f, 148.5f)
                quadTo(363f, 140f, 350f, 140f)
                quadTo(337f, 140f, 328.5f, 148.5f)
                quadTo(320f, 157f, 320f, 170f)
                lineTo(320f, 590f)
                quadTo(320f, 603f, 328.5f, 611.5f)
                quadTo(337f, 620f, 350f, 620f)
                quadTo(363f, 620f, 371.5f, 611.5f)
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
