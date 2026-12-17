package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Nightlife: ImageVector
    get() {
        if (_Nightlife != null) {
            return _Nightlife!!
        }
        _Nightlife = ImageVector.Builder(
            name = "Nightlife",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261f, 740f)
                lineTo(261f, 536f)
                lineTo(71f, 246f)
                quadTo(61f, 231f, 69.5f, 215.5f)
                quadTo(78f, 200f, 96f, 200f)
                lineTo(486f, 200f)
                quadTo(504f, 200f, 512.5f, 215.5f)
                quadTo(521f, 231f, 511f, 246f)
                lineTo(321f, 536f)
                lineTo(321f, 740f)
                lineTo(375f, 740f)
                quadTo(388f, 740f, 396.5f, 748.5f)
                quadTo(405f, 757f, 405f, 770f)
                quadTo(405f, 783f, 396.5f, 791.5f)
                quadTo(388f, 800f, 375f, 800f)
                lineTo(207f, 800f)
                quadTo(194f, 800f, 185.5f, 791.5f)
                quadTo(177f, 783f, 177f, 770f)
                quadTo(177f, 757f, 185.5f, 748.5f)
                quadTo(194f, 740f, 207f, 740f)
                lineTo(261f, 740f)
                close()
                moveTo(200f, 346f)
                lineTo(382f, 346f)
                lineTo(437f, 260f)
                lineTo(145f, 260f)
                lineTo(200f, 346f)
                close()
                moveTo(552.5f, 767.5f)
                quadTo(520f, 735f, 520f, 685f)
                quadTo(520f, 635f, 552.5f, 602.5f)
                quadTo(585f, 570f, 635f, 570f)
                quadTo(650f, 570f, 663.5f, 573f)
                quadTo(677f, 576f, 690f, 581f)
                lineTo(690f, 230f)
                quadTo(690f, 217f, 698.5f, 208.5f)
                quadTo(707f, 200f, 720f, 200f)
                lineTo(831f, 200f)
                quadTo(851f, 200f, 865.5f, 214.5f)
                quadTo(880f, 229f, 880f, 249f)
                quadTo(880f, 269f, 865.5f, 284f)
                quadTo(851f, 299f, 831f, 299f)
                lineTo(750f, 299f)
                lineTo(750f, 685f)
                quadTo(750f, 735f, 717.5f, 767.5f)
                quadTo(685f, 800f, 635f, 800f)
                quadTo(585f, 800f, 552.5f, 767.5f)
                close()
            }
        }.build()
        return _Nightlife!!
    }

@Suppress("ObjectPropertyName")
private var _Nightlife: ImageVector? = null
