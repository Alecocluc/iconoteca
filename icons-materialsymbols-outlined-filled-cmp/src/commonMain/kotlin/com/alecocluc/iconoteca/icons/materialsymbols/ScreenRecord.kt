package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ScreenRecord: ImageVector
    get() {
        if (_ScreenRecord != null) {
            return _ScreenRecord!!
        }
        _ScreenRecord = ImageVector.Builder(
            name = "ScreenRecord",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(159f, 717f)
                quadTo(122f, 666f, 101f, 606.5f)
                quadTo(80f, 547f, 80f, 480f)
                quadTo(80f, 413f, 100.5f, 353f)
                quadTo(121f, 293f, 158f, 243f)
                lineTo(201f, 286f)
                quadTo(172f, 328f, 156f, 377f)
                quadTo(140f, 426f, 140f, 480f)
                quadTo(140f, 534f, 156.5f, 583.5f)
                quadTo(173f, 633f, 202f, 675f)
                lineTo(159f, 717f)
                close()
                moveTo(480f, 880f)
                quadTo(414f, 880f, 353.5f, 859.5f)
                quadTo(293f, 839f, 243f, 802f)
                lineTo(286f, 759f)
                quadTo(328f, 788f, 377f, 804f)
                quadTo(426f, 820f, 480f, 820f)
                quadTo(534f, 820f, 583f, 804f)
                quadTo(632f, 788f, 674f, 759f)
                lineTo(717f, 802f)
                quadTo(667f, 839f, 607f, 859.5f)
                quadTo(547f, 880f, 480f, 880f)
                close()
                moveTo(802f, 718f)
                lineTo(759f, 675f)
                quadTo(788f, 633f, 804f, 583.5f)
                quadTo(820f, 534f, 820f, 480f)
                quadTo(820f, 426f, 804f, 377f)
                quadTo(788f, 328f, 759f, 286f)
                lineTo(802f, 243f)
                quadTo(839f, 293f, 859.5f, 353f)
                quadTo(880f, 413f, 880f, 480f)
                quadTo(880f, 547f, 859.5f, 607f)
                quadTo(839f, 667f, 802f, 718f)
                close()
                moveTo(285f, 201f)
                lineTo(242f, 158f)
                quadTo(293f, 121f, 353f, 100.5f)
                quadTo(413f, 80f, 480f, 80f)
                quadTo(547f, 80f, 607f, 101f)
                quadTo(667f, 122f, 718f, 159f)
                lineTo(675f, 202f)
                quadTo(633f, 173f, 584f, 156.5f)
                quadTo(535f, 140f, 480f, 140f)
                quadTo(426f, 140f, 376.5f, 156f)
                quadTo(327f, 172f, 285f, 201f)
                close()
                moveTo(480f, 670f)
                quadTo(401f, 670f, 345.5f, 614.5f)
                quadTo(290f, 559f, 290f, 480f)
                quadTo(290f, 401f, 345.5f, 345.5f)
                quadTo(401f, 290f, 480f, 290f)
                quadTo(559f, 290f, 614.5f, 345.5f)
                quadTo(670f, 401f, 670f, 480f)
                quadTo(670f, 559f, 614.5f, 614.5f)
                quadTo(559f, 670f, 480f, 670f)
                close()
            }
        }.build()
        return _ScreenRecord!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenRecord: ImageVector? = null
