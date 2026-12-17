package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Whatshot: ImageVector
    get() {
        if (_Whatshot != null) {
            return _Whatshot!!
        }
        _Whatshot = ImageVector.Builder(
            name = "Whatshot",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(414f, 880f, 353f, 860f)
                quadTo(292f, 840f, 241f, 802f)
                lineTo(285f, 758f)
                quadTo(329f, 788f, 379f, 804f)
                quadTo(429f, 820f, 480f, 820f)
                quadTo(623f, 820f, 721.5f, 721.5f)
                quadTo(820f, 623f, 820f, 480f)
                quadTo(820f, 337f, 721.5f, 238.5f)
                quadTo(623f, 140f, 480f, 140f)
                quadTo(337f, 140f, 238.5f, 238.5f)
                quadTo(140f, 337f, 140f, 480f)
                lineTo(80f, 480f)
                quadTo(80f, 397f, 111.5f, 324.5f)
                quadTo(143f, 252f, 197.5f, 197.5f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 635.5f, 111.5f)
                quadTo(708f, 143f, 762.5f, 197.5f)
                quadTo(817f, 252f, 848.5f, 324.5f)
                quadTo(880f, 397f, 880f, 479.5f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 762.5f, 762.5f)
                quadTo(708f, 817f, 635.5f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(147f, 700f)
                lineTo(311f, 536f)
                lineTo(438f, 647f)
                lineTo(659f, 426f)
                lineTo(659f, 558f)
                lineTo(719f, 558f)
                lineTo(719f, 328f)
                lineTo(489f, 328f)
                lineTo(489f, 388f)
                lineTo(621f, 388f)
                lineTo(436f, 573f)
                lineTo(309f, 462f)
                lineTo(119f, 652f)
                quadTo(126f, 666f, 132.5f, 677.5f)
                quadTo(139f, 689f, 147f, 700f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Whatshot!!
    }

@Suppress("ObjectPropertyName")
private var _Whatshot: ImageVector? = null
