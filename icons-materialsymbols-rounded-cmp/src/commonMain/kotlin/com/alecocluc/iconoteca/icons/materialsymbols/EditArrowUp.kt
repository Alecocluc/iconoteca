package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EditArrowUp: ImageVector
    get() {
        if (_EditArrowUp != null) {
            return _EditArrowUp!!
        }
        _EditArrowUp = ImageVector.Builder(
            name = "EditArrowUp",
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
                moveTo(762f, 274f)
                lineTo(725f, 311f)
                quadTo(716f, 320f, 704f, 320f)
                quadTo(692f, 320f, 683f, 311f)
                quadTo(674f, 302f, 674f, 290f)
                quadTo(674f, 278f, 683f, 269f)
                lineTo(770f, 182f)
                quadTo(779f, 173f, 791.5f, 173f)
                quadTo(804f, 173f, 813f, 182f)
                lineTo(900f, 269f)
                quadTo(909f, 278f, 909f, 290f)
                quadTo(909f, 302f, 900f, 311f)
                quadTo(891f, 320f, 879f, 320f)
                quadTo(867f, 320f, 858f, 311f)
                lineTo(822f, 275f)
                lineTo(822f, 770f)
                quadTo(822f, 783f, 813.5f, 791.5f)
                quadTo(805f, 800f, 792f, 800f)
                quadTo(779f, 800f, 770.5f, 791.5f)
                quadTo(762f, 783f, 762f, 770f)
                lineTo(762f, 274f)
                close()
            }
        }.build()
        return _EditArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _EditArrowUp: ImageVector? = null
