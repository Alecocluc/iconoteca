package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CinematicBlur: ImageVector
    get() {
        if (_CinematicBlur != null) {
            return _CinematicBlur!!
        }
        _CinematicBlur = ImageVector.Builder(
            name = "CinematicBlur",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 120f)
                lineTo(198f, 239f)
                quadTo(206f, 254f, 220f, 263f)
                quadTo(234f, 272f, 251f, 272f)
                quadTo(283f, 272f, 300f, 244.5f)
                quadTo(317f, 217f, 303f, 188f)
                lineTo(270f, 120f)
                lineTo(359f, 120f)
                lineTo(417f, 239f)
                quadTo(425f, 254f, 439f, 263f)
                quadTo(453f, 272f, 470f, 272f)
                quadTo(502f, 272f, 519f, 244.5f)
                quadTo(536f, 217f, 522f, 188f)
                lineTo(489f, 120f)
                lineTo(578f, 120f)
                lineTo(636f, 239f)
                quadTo(644f, 254f, 658f, 263f)
                quadTo(672f, 272f, 689f, 272f)
                quadTo(721f, 272f, 738f, 244.5f)
                quadTo(755f, 217f, 741f, 188f)
                lineTo(708f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 862f, 822f)
                quadTo(844f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                close()
                moveTo(343f, 720f)
                lineTo(617f, 720f)
                quadTo(627f, 720f, 633.5f, 713.5f)
                quadTo(640f, 707f, 640f, 697f)
                quadTo(639f, 673f, 628f, 653.5f)
                quadTo(617f, 634f, 598f, 623f)
                quadTo(576f, 611f, 548.5f, 605.5f)
                quadTo(521f, 600f, 480f, 600f)
                quadTo(440f, 600f, 412.5f, 605.5f)
                quadTo(385f, 611f, 363f, 623f)
                quadTo(343f, 634f, 332f, 653.5f)
                quadTo(321f, 673f, 320f, 697f)
                quadTo(320f, 707f, 326.5f, 713.5f)
                quadTo(333f, 720f, 343f, 720f)
                close()
                moveTo(532.5f, 518.5f)
                quadTo(554f, 497f, 554f, 466f)
                quadTo(554f, 435f, 532.5f, 413.5f)
                quadTo(511f, 392f, 480f, 392f)
                quadTo(449f, 392f, 427.5f, 413.5f)
                quadTo(406f, 435f, 406f, 466f)
                quadTo(406f, 497f, 427.5f, 518.5f)
                quadTo(449f, 540f, 480f, 540f)
                quadTo(511f, 540f, 532.5f, 518.5f)
                close()
            }
        }.build()
        return _CinematicBlur!!
    }

@Suppress("ObjectPropertyName")
private var _CinematicBlur: ImageVector? = null
