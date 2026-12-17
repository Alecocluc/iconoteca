package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Stars: ImageVector
    get() {
        if (_Stars != null) {
            return _Stars!!
        }
        _Stars = ImageVector.Builder(
            name = "Stars",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 598f)
                lineTo(602f, 691f)
                quadTo(611f, 698f, 619.5f, 691.5f)
                quadTo(628f, 685f, 625f, 674f)
                lineTo(576f, 523f)
                lineTo(697f, 437f)
                quadTo(706f, 430f, 703f, 420f)
                quadTo(700f, 410f, 689f, 410f)
                lineTo(541f, 410f)
                lineTo(494f, 254f)
                quadTo(491f, 243f, 480.5f, 243f)
                quadTo(470f, 243f, 466f, 254f)
                lineTo(418f, 410f)
                lineTo(270f, 410f)
                quadTo(259f, 410f, 256f, 420f)
                quadTo(253f, 430f, 262f, 437f)
                lineTo(383f, 523f)
                lineTo(335f, 675f)
                quadTo(332f, 686f, 340.5f, 692f)
                quadTo(349f, 698f, 358f, 691f)
                lineTo(480f, 598f)
                close()
                moveTo(480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 396f, 110.5f, 323f)
                quadTo(141f, 250f, 195f, 196f)
                quadTo(249f, 142f, 322f, 111f)
                quadTo(395f, 80f, 480f, 80f)
                quadTo(564f, 80f, 637f, 111f)
                quadTo(710f, 142f, 764f, 196f)
                quadTo(818f, 250f, 849f, 323f)
                quadTo(880f, 396f, 880f, 480f)
                quadTo(880f, 565f, 849f, 638f)
                quadTo(818f, 711f, 764f, 765f)
                quadTo(710f, 819f, 637f, 849.5f)
                quadTo(564f, 880f, 480f, 880f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(480f, 820f)
                quadTo(625f, 820f, 722.5f, 722.5f)
                quadTo(820f, 625f, 820f, 480f)
                quadTo(820f, 335f, 722.5f, 237.5f)
                quadTo(625f, 140f, 480f, 140f)
                quadTo(335f, 140f, 237.5f, 237.5f)
                quadTo(140f, 335f, 140f, 480f)
                quadTo(140f, 625f, 237.5f, 722.5f)
                quadTo(335f, 820f, 480f, 820f)
                close()
            }
        }.build()
        return _Stars!!
    }

@Suppress("ObjectPropertyName")
private var _Stars: ImageVector? = null
