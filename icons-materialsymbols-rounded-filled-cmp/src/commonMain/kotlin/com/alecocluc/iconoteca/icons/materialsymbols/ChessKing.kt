package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ChessKing: ImageVector
    get() {
        if (_ChessKing != null) {
            return _ChessKing!!
        }
        _ChessKing = ImageVector.Builder(
            name = "ChessKing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225f, 408f)
                quadTo(205f, 385f, 193.5f, 356f)
                quadTo(182f, 327f, 182f, 294f)
                quadTo(182f, 222f, 233.5f, 171f)
                quadTo(285f, 120f, 357f, 120f)
                quadTo(382f, 120f, 405.5f, 127f)
                quadTo(429f, 134f, 450f, 148f)
                lineTo(450f, 71f)
                quadTo(450f, 58f, 458.5f, 49.5f)
                quadTo(467f, 41f, 480f, 41f)
                quadTo(493f, 41f, 501.5f, 49.5f)
                quadTo(510f, 58f, 510f, 71f)
                lineTo(510f, 148f)
                quadTo(531f, 134f, 554.5f, 127f)
                quadTo(578f, 120f, 604f, 120f)
                quadTo(676f, 120f, 727f, 171f)
                quadTo(778f, 222f, 778f, 294f)
                quadTo(778f, 327f, 766.5f, 356f)
                quadTo(755f, 385f, 735f, 408f)
                lineTo(225f, 408f)
                close()
                moveTo(180f, 880f)
                quadTo(155f, 880f, 137.5f, 862.5f)
                quadTo(120f, 845f, 120f, 820f)
                lineTo(120f, 715f)
                quadTo(120f, 691f, 138f, 673f)
                quadTo(156f, 655f, 180f, 655f)
                lineTo(253f, 655f)
                lineTo(269f, 528f)
                lineTo(150f, 528f)
                quadTo(137f, 528f, 128.5f, 519.5f)
                quadTo(120f, 511f, 120f, 498f)
                quadTo(120f, 485f, 128.5f, 476.5f)
                quadTo(137f, 468f, 150f, 468f)
                lineTo(810f, 468f)
                quadTo(823f, 468f, 831.5f, 476.5f)
                quadTo(840f, 485f, 840f, 498f)
                quadTo(840f, 511f, 831.5f, 519.5f)
                quadTo(823f, 528f, 810f, 528f)
                lineTo(692f, 528f)
                lineTo(708f, 655f)
                lineTo(780f, 655f)
                quadTo(804f, 655f, 822f, 673f)
                quadTo(840f, 691f, 840f, 715f)
                lineTo(840f, 820f)
                quadTo(840f, 845f, 822.5f, 862.5f)
                quadTo(805f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
            }
        }.build()
        return _ChessKing!!
    }

@Suppress("ObjectPropertyName")
private var _ChessKing: ImageVector? = null
