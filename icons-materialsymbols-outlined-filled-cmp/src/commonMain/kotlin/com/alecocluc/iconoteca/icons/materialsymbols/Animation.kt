package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Animation: ImageVector
    get() {
        if (_Animation != null) {
            return _Animation!!
        }
        _Animation = ImageVector.Builder(
            name = "Animation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(354f, 880f)
                quadTo(298f, 880f, 248f, 859.5f)
                quadTo(198f, 839f, 159f, 800f)
                quadTo(121f, 762f, 100.5f, 712.5f)
                quadTo(80f, 663f, 80f, 606f)
                quadTo(80f, 526f, 121.5f, 460f)
                quadTo(163f, 394f, 232f, 362f)
                quadTo(252f, 320f, 285f, 287f)
                quadTo(318f, 254f, 362f, 232f)
                quadTo(394f, 161f, 459.5f, 120.5f)
                quadTo(525f, 80f, 607f, 80f)
                quadTo(663f, 80f, 712.5f, 100.5f)
                quadTo(762f, 121f, 800f, 160f)
                quadTo(838f, 199f, 859f, 248f)
                quadTo(880f, 297f, 880f, 353f)
                quadTo(880f, 437f, 841.5f, 499.5f)
                quadTo(803f, 562f, 728f, 598f)
                quadTo(708f, 642f, 675.5f, 674.5f)
                quadTo(643f, 707f, 598f, 728f)
                quadTo(566f, 799f, 500.5f, 839.5f)
                quadTo(435f, 880f, 354f, 880f)
                close()
                moveTo(354f, 820f)
                quadTo(399f, 820f, 440.5f, 800.5f)
                quadTo(482f, 781f, 508f, 749f)
                quadTo(445f, 756f, 387.5f, 736.5f)
                quadTo(330f, 717f, 286f, 674f)
                quadTo(242f, 631f, 223f, 573f)
                quadTo(204f, 515f, 211f, 452f)
                quadTo(178f, 478f, 159f, 519.5f)
                quadTo(140f, 561f, 140f, 606f)
                quadTo(140f, 651f, 156f, 690f)
                quadTo(172f, 729f, 202f, 758f)
                quadTo(232f, 787f, 270.5f, 803.5f)
                quadTo(309f, 820f, 354f, 820f)
                close()
                moveTo(480f, 693f)
                quadTo(525f, 693f, 566f, 674f)
                quadTo(607f, 655f, 635f, 622f)
                quadTo(572f, 629f, 515f, 608.5f)
                quadTo(458f, 588f, 415f, 544f)
                quadTo(371f, 499f, 351f, 441.5f)
                quadTo(331f, 384f, 339f, 321f)
                quadTo(299f, 359f, 283f, 394.5f)
                quadTo(267f, 430f, 267f, 480f)
                quadTo(267f, 524f, 283f, 563f)
                quadTo(299f, 602f, 329f, 632f)
                quadTo(358f, 661f, 397f, 677f)
                quadTo(436f, 693f, 480f, 693f)
                close()
            }
        }.build()
        return _Animation!!
    }

@Suppress("ObjectPropertyName")
private var _Animation: ImageVector? = null
