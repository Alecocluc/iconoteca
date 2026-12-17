package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Favorite: ImageVector
    get() {
        if (_Favorite != null) {
            return _Favorite!!
        }
        _Favorite = ImageVector.Builder(
            name = "Favorite",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458f, 816f)
                quadTo(447f, 812f, 439f, 804f)
                lineTo(386f, 755f)
                quadTo(262f, 640f, 171f, 535.5f)
                quadTo(80f, 431f, 80f, 317f)
                quadTo(80f, 227f, 140.5f, 166.5f)
                quadTo(201f, 106f, 290f, 106f)
                quadTo(341f, 106f, 391f, 130.5f)
                quadTo(441f, 155f, 480f, 211f)
                quadTo(524f, 155f, 571f, 130.5f)
                quadTo(618f, 106f, 670f, 106f)
                quadTo(759f, 106f, 819.5f, 166.5f)
                quadTo(880f, 227f, 880f, 317f)
                quadTo(880f, 431f, 789f, 535.5f)
                quadTo(698f, 640f, 574f, 755f)
                lineTo(521f, 804f)
                quadTo(513f, 812f, 502f, 816f)
                quadTo(491f, 820f, 480f, 820f)
                quadTo(469f, 820f, 458f, 816f)
                close()
            }
        }.build()
        return _Favorite!!
    }

@Suppress("ObjectPropertyName")
private var _Favorite: ImageVector? = null
