package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CinematicBlur: ImageVector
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
                lineTo(214f, 272f)
                lineTo(344f, 272f)
                lineTo(270f, 120f)
                lineTo(359f, 120f)
                lineTo(433f, 272f)
                lineTo(563f, 272f)
                lineTo(489f, 120f)
                lineTo(578f, 120f)
                lineTo(652f, 272f)
                lineTo(782f, 272f)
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
                moveTo(140f, 332f)
                lineTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 332f)
                lineTo(140f, 332f)
                close()
                moveTo(140f, 332f)
                lineTo(140f, 780f)
                lineTo(140f, 332f)
                close()
                moveTo(320f, 720f)
                lineTo(640f, 720f)
                lineTo(640f, 688f)
                quadTo(640f, 646f, 597.5f, 623f)
                quadTo(555f, 600f, 480f, 600f)
                quadTo(405f, 600f, 362.5f, 623f)
                quadTo(320f, 646f, 320f, 688f)
                lineTo(320f, 720f)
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
