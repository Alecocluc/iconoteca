package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EditArrowDown: ImageVector
    get() {
        if (_EditArrowDown != null) {
            return _EditArrowDown!!
        }
        _EditArrowDown = ImageVector.Builder(
            name = "EditArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 716f)
                quadTo(137f, 716f, 128.5f, 707.5f)
                quadTo(120f, 699f, 120f, 686f)
                lineTo(120f, 587f)
                quadTo(120f, 575f, 125f, 563.5f)
                quadTo(130f, 552f, 138f, 544f)
                lineTo(429f, 252f)
                quadTo(447f, 234f, 472f, 234f)
                quadTo(497f, 234f, 514f, 252f)
                lineTo(582f, 321f)
                quadTo(599f, 338f, 599f, 363f)
                quadTo(599f, 388f, 582f, 405f)
                lineTo(291f, 698f)
                quadTo(283f, 706f, 271.5f, 711f)
                quadTo(260f, 716f, 248f, 716f)
                lineTo(150f, 716f)
                close()
                moveTo(180f, 656f)
                lineTo(249f, 656f)
                lineTo(427f, 475f)
                lineTo(393f, 441f)
                lineTo(359f, 407f)
                lineTo(180f, 586f)
                lineTo(180f, 656f)
                close()
                moveTo(471f, 433f)
                lineTo(403f, 364f)
                lineTo(471f, 433f)
                close()
                moveTo(770f, 779f)
                lineTo(683f, 692f)
                quadTo(674f, 683f, 674f, 671f)
                quadTo(674f, 659f, 683f, 650f)
                quadTo(692f, 641f, 704f, 641f)
                quadTo(716f, 641f, 725f, 650f)
                lineTo(761f, 686f)
                lineTo(761f, 190f)
                quadTo(761f, 177f, 769.5f, 169f)
                quadTo(778f, 161f, 791f, 161f)
                quadTo(804f, 161f, 812.5f, 169.5f)
                quadTo(821f, 178f, 821f, 191f)
                lineTo(821f, 687f)
                lineTo(858f, 650f)
                quadTo(867f, 641f, 879f, 641f)
                quadTo(891f, 641f, 900f, 650f)
                quadTo(909f, 659f, 909f, 671f)
                quadTo(909f, 683f, 900f, 692f)
                lineTo(813f, 779f)
                quadTo(804f, 788f, 791.5f, 788f)
                quadTo(779f, 788f, 770f, 779f)
                close()
            }
        }.build()
        return _EditArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _EditArrowDown: ImageVector? = null
