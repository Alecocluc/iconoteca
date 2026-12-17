package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ChessBishop: ImageVector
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
                lineTo(479.5f, 40f)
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
                moveTo(501.5f, 293.32f)
                quadTo(510f, 284.65f, 510f, 271.82f)
                quadTo(510f, 259f, 501.32f, 250.5f)
                quadTo(492.65f, 242f, 479.82f, 242f)
                quadTo(467f, 242f, 458.5f, 250.68f)
                quadTo(450f, 259.35f, 450f, 272.18f)
                quadTo(450f, 285f, 458.68f, 293.5f)
                quadTo(467.35f, 302f, 480.18f, 302f)
                quadTo(493f, 302f, 501.5f, 293.32f)
                close()
            }
        }.build()
        return _ChessBishop!!
    }

@Suppress("ObjectPropertyName")
private var _ChessBishop: ImageVector? = null
