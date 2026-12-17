package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.VerticalAlignBottom: ImageVector
    get() {
        if (_VerticalAlignBottom != null) {
            return _VerticalAlignBottom!!
        }
        _VerticalAlignBottom = ImageVector.Builder(
            name = "VerticalAlignBottom",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 840f)
                quadTo(177f, 840f, 168.5f, 831.5f)
                quadTo(160f, 823f, 160f, 810f)
                quadTo(160f, 797f, 168.5f, 788.5f)
                quadTo(177f, 780f, 190f, 780f)
                lineTo(770f, 780f)
                quadTo(783f, 780f, 791.5f, 788.5f)
                quadTo(800f, 797f, 800f, 810f)
                quadTo(800f, 823f, 791.5f, 831.5f)
                quadTo(783f, 840f, 770f, 840f)
                lineTo(190f, 840f)
                close()
                moveTo(469f, 706f)
                quadTo(464f, 704f, 459f, 699f)
                lineTo(307f, 547f)
                quadTo(298f, 538f, 298.5f, 525.5f)
                quadTo(299f, 513f, 308f, 504f)
                quadTo(317f, 495f, 329.5f, 495f)
                quadTo(342f, 495f, 351f, 504f)
                lineTo(450f, 604f)
                lineTo(450f, 150f)
                quadTo(450f, 137f, 458.5f, 128.5f)
                quadTo(467f, 120f, 480f, 120f)
                quadTo(493f, 120f, 501.5f, 128.5f)
                quadTo(510f, 137f, 510f, 150f)
                lineTo(510f, 604f)
                lineTo(606f, 508f)
                quadTo(615f, 499f, 627f, 499.5f)
                quadTo(639f, 500f, 648f, 509f)
                quadTo(657f, 518f, 657f, 530.5f)
                quadTo(657f, 543f, 648f, 552f)
                lineTo(501f, 699f)
                quadTo(496f, 704f, 491f, 706f)
                quadTo(486f, 708f, 480f, 708f)
                quadTo(474f, 708f, 469f, 706f)
                close()
            }
        }.build()
        return _VerticalAlignBottom!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalAlignBottom: ImageVector? = null
