package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Favorite: ImageVector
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
                moveTo(458.19f, 816f)
                quadTo(447f, 812f, 439f, 804f)
                lineTo(386f, 755f)
                quadTo(262f, 640f, 171f, 535.5f)
                quadTo(80f, 431f, 80f, 317f)
                quadTo(80f, 226.85f, 140.5f, 166.42f)
                quadTo(201f, 106f, 290f, 106f)
                quadTo(341f, 106f, 391f, 130.5f)
                quadTo(441f, 155f, 480f, 211f)
                quadTo(524f, 155f, 571f, 130.5f)
                quadTo(618f, 106f, 670f, 106f)
                quadTo(759f, 106f, 819.5f, 166.42f)
                quadTo(880f, 226.85f, 880f, 317f)
                quadTo(880f, 431f, 789f, 535.5f)
                quadTo(698f, 640f, 574f, 755f)
                lineTo(521f, 804f)
                quadTo(512.75f, 812.38f, 501.88f, 816.19f)
                quadTo(491f, 820f, 480.19f, 820f)
                quadTo(469.39f, 820f, 458.19f, 816f)
                close()
                moveTo(454f, 277f)
                quadTo(427f, 228f, 383f, 197f)
                quadTo(339f, 166f, 290f, 166f)
                quadTo(224f, 166f, 182f, 208.5f)
                quadTo(140f, 251f, 140f, 317.43f)
                quadTo(140f, 375f, 178.88f, 438.65f)
                quadTo(217.76f, 502.31f, 271.88f, 562.15f)
                quadTo(326f, 622f, 384f, 673.5f)
                quadTo(442f, 725f, 480f, 760f)
                quadTo(518f, 726f, 576f, 674f)
                quadTo(634f, 622f, 688f, 561.5f)
                quadTo(742f, 501f, 781f, 437.31f)
                quadTo(820f, 373.62f, 820f, 317f)
                quadTo(820f, 251f, 777.5f, 208.5f)
                quadTo(735f, 166f, 670f, 166f)
                quadTo(620f, 166f, 576.5f, 196.5f)
                quadTo(533f, 227f, 504f, 277f)
                quadTo(499f, 285f, 493f, 288.5f)
                quadTo(487f, 292f, 479f, 292f)
                quadTo(471f, 292f, 464.5f, 288.5f)
                quadTo(458f, 285f, 454f, 277f)
                close()
                moveTo(480f, 463f)
                close()
            }
        }.build()
        return _Favorite!!
    }

@Suppress("ObjectPropertyName")
private var _Favorite: ImageVector? = null
