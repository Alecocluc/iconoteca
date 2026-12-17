package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Book2: ImageVector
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
                moveTo(220f, 640f)
                quadTo(235f, 630f, 252.5f, 625f)
                quadTo(270f, 620f, 290f, 620f)
                lineTo(320f, 620f)
                lineTo(320f, 140f)
                lineTo(290f, 140f)
                quadTo(260.83f, 140f, 240.42f, 160.42f)
                quadTo(220f, 180.83f, 220f, 210f)
                lineTo(220f, 640f)
                close()
                moveTo(380f, 620f)
                lineTo(740f, 620f)
                lineTo(740f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 620f)
                close()
                moveTo(220f, 640f)
                lineTo(220f, 140f)
                lineTo(220f, 640f)
                close()
                moveTo(290f, 880f)
                quadTo(236.14f, 880f, 198.07f, 841.93f)
                quadTo(160f, 803.86f, 160f, 750f)
                lineTo(160f, 210f)
                quadTo(160f, 156.14f, 198.07f, 118.07f)
                quadTo(236.14f, 80f, 290f, 80f)
                lineTo(740f, 80f)
                quadTo(764.75f, 80f, 782.38f, 97.62f)
                quadTo(800f, 115.25f, 800f, 140f)
                lineTo(800f, 655f)
                quadTo(800f, 664.14f, 795f, 671.57f)
                quadTo(790f, 679f, 781f, 683f)
                quadTo(762f, 691f, 751f, 708.77f)
                quadTo(740f, 726.53f, 740f, 749.77f)
                quadTo(740f, 773f, 750.93f, 790.59f)
                quadTo(761.87f, 808.18f, 781f, 816f)
                quadTo(790f, 820f, 795f, 829f)
                quadTo(800f, 838f, 800f, 850f)
                quadTo(800f, 862.44f, 791.38f, 871.22f)
                quadTo(782.75f, 880f, 770f, 880f)
                lineTo(290f, 880f)
                close()
                moveTo(289.54f, 820f)
                lineTo(699f, 820f)
                quadTo(690f, 805f, 685f, 787f)
                quadTo(680f, 769f, 680f, 750f)
                quadTo(680f, 730f, 685f, 712.5f)
                quadTo(690f, 695f, 700f, 680f)
                lineTo(289.61f, 680f)
                quadTo(261f, 680f, 240.5f, 700.42f)
                quadTo(220f, 720.83f, 220f, 750f)
                quadTo(220f, 779f, 240.5f, 799.5f)
                quadTo(261f, 820f, 289.54f, 820f)
                close()
            }
        }.build()
        return _Book2!!
    }

@Suppress("ObjectPropertyName")
private var _Book2: ImageVector? = null
