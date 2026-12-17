package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Labs: ImageVector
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
                lineTo(200f, 320f)
                lineTo(200f, 80f)
                lineTo(760f, 80f)
                lineTo(760f, 320f)
                lineTo(680f, 320f)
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
                lineTo(480f, 660f)
                lineTo(480f, 600f)
                lineTo(620f, 600f)
                lineTo(620f, 500f)
                lineTo(480f, 500f)
                lineTo(480f, 440f)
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
