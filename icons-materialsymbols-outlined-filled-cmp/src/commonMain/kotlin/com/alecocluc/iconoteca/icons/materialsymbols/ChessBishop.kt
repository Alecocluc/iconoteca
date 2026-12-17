package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChessBishop: ImageVector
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
                lineTo(270f, 314f)
                quadTo(259f, 296f, 261.5f, 275.5f)
                quadTo(264f, 255f, 279f, 240f)
                lineTo(480f, 40f)
                lineTo(681f, 240f)
                quadTo(695f, 254f, 698f, 274.5f)
                quadTo(701f, 295f, 690f, 313f)
                lineTo(634f, 407f)
                lineTo(717f, 407f)
                lineTo(717f, 467f)
                lineTo(618f, 467f)
                quadTo(647f, 534f, 693.5f, 590f)
                quadTo(740f, 646f, 800f, 688f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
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
            }
        }.build()
        return _ChessBishop!!
    }

@Suppress("ObjectPropertyName")
private var _ChessBishop: ImageVector? = null
