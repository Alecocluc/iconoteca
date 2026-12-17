package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Labs: ImageVector
    get() {
        if (_Labs != null) {
            return _Labs!!
        }
        _Labs = ImageVector.Builder(
            name = "Labs",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(397f, 880f, 338.5f, 821.5f)
                quadTo(280f, 763f, 280f, 680f)
                lineTo(280f, 320f)
                quadTo(247f, 320f, 223.5f, 296.5f)
                quadTo(200f, 273f, 200f, 240f)
                lineTo(200f, 160f)
                quadTo(200f, 127f, 223.5f, 103.5f)
                quadTo(247f, 80f, 280f, 80f)
                lineTo(680f, 80f)
                quadTo(713f, 80f, 736.5f, 103.5f)
                quadTo(760f, 127f, 760f, 160f)
                lineTo(760f, 240f)
                quadTo(760f, 273f, 736.5f, 296.5f)
                quadTo(713f, 320f, 680f, 320f)
                lineTo(680f, 680f)
                quadTo(680f, 763f, 621.5f, 821.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(260f, 260f)
                lineTo(700f, 260f)
                lineTo(700f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 260f)
                close()
                moveTo(579f, 779.17f)
                quadTo(620f, 738.33f, 620f, 680f)
                lineTo(620f, 660f)
                lineTo(510f, 660f)
                quadTo(497.25f, 660f, 488.63f, 651.32f)
                quadTo(480f, 642.65f, 480f, 629.82f)
                quadTo(480f, 617f, 488.63f, 608.5f)
                quadTo(497.25f, 600f, 510f, 600f)
                lineTo(620f, 600f)
                lineTo(620f, 500f)
                lineTo(510f, 500f)
                quadTo(497.25f, 500f, 488.63f, 491.32f)
                quadTo(480f, 482.65f, 480f, 469.82f)
                quadTo(480f, 457f, 488.63f, 448.5f)
                quadTo(497.25f, 440f, 510f, 440f)
                lineTo(620f, 440f)
                lineTo(620f, 320f)
                lineTo(340f, 320f)
                lineTo(340f, 680f)
                quadTo(340f, 738.33f, 380.76f, 779.17f)
                quadTo(421.53f, 820f, 479.76f, 820f)
                quadTo(538f, 820f, 579f, 779.17f)
                close()
                moveTo(260f, 260f)
                lineTo(260f, 140f)
                lineTo(260f, 260f)
                close()
            }
        }.build()
        return _Labs!!
    }

@Suppress("ObjectPropertyName")
private var _Labs: ImageVector? = null
