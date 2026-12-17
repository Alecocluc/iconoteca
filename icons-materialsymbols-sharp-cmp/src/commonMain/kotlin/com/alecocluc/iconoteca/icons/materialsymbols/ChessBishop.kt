package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ChessBishop: ImageVector
    get() {
        if (_ChessBishop != null) {
            return _ChessBishop!!
        }
        _ChessBishop = ImageVector.Builder(
            name = "ChessBishop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 688f)
                quadTo(220f, 646f, 266f, 590f)
                quadTo(312f, 534f, 341f, 467f)
                lineTo(243f, 467f)
                lineTo(243f, 407f)
                lineTo(326f, 407f)
                lineTo(245f, 274f)
                lineTo(480f, 40f)
                lineTo(714f, 273f)
                lineTo(634f, 407f)
                lineTo(717f, 407f)
                lineTo(717f, 467f)
                lineTo(618f, 467f)
                quadTo(647f, 534f, 693.5f, 590f)
                quadTo(740f, 646f, 800f, 688f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 720f)
                quadTo(677f, 670f, 629f, 606.5f)
                quadTo(581f, 543f, 555f, 467f)
                lineTo(405f, 467f)
                quadTo(379f, 543f, 331f, 606.5f)
                quadTo(283f, 670f, 220f, 720f)
                lineTo(220f, 820f)
                close()
                moveTo(396f, 407f)
                lineTo(564f, 407f)
                lineTo(638f, 283f)
                lineTo(480f, 125f)
                lineTo(321f, 283f)
                lineTo(396f, 407f)
                close()
                moveTo(501.5f, 293.5f)
                quadTo(510f, 285f, 510f, 272f)
                quadTo(510f, 259f, 501.5f, 250.5f)
                quadTo(493f, 242f, 480f, 242f)
                quadTo(467f, 242f, 458.5f, 250.5f)
                quadTo(450f, 259f, 450f, 272f)
                quadTo(450f, 285f, 458.5f, 293.5f)
                quadTo(467f, 302f, 480f, 302f)
                quadTo(493f, 302f, 501.5f, 293.5f)
                close()
                moveTo(480f, 820f)
                close()
                moveTo(480f, 125f)
                close()
            }
        }.build()
        return _ChessBishop!!
    }

@Suppress("ObjectPropertyName")
private var _ChessBishop: ImageVector? = null
