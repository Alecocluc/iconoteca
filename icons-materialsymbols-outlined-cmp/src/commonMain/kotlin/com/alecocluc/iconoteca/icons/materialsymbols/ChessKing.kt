package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ChessKing: ImageVector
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
                moveTo(480f, 253f)
                lineTo(433f, 210f)
                quadTo(416.62f, 196.15f, 397.31f, 188.08f)
                quadTo(378f, 180f, 356.51f, 180f)
                quadTo(309f, 180f, 275.5f, 213.08f)
                quadTo(242f, 246.17f, 242f, 294.08f)
                quadTo(242f, 342f, 275.35f, 375f)
                quadTo(308.7f, 408f, 357f, 408f)
                lineTo(225f, 408f)
                quadTo(205f, 385f, 193.5f, 355.83f)
                quadTo(182f, 326.67f, 182f, 294f)
                quadTo(182f, 221.5f, 233.5f, 170.75f)
                quadTo(285f, 120f, 357f, 120f)
                quadTo(381.79f, 120f, 405.39f, 127f)
                quadTo(429f, 134f, 450f, 148f)
                lineTo(450f, 41f)
                lineTo(510f, 41f)
                lineTo(510f, 148f)
                quadTo(531f, 134f, 554.5f, 127f)
                quadTo(578f, 120f, 604f, 120f)
                quadTo(676.5f, 120f, 727.25f, 170.75f)
                quadTo(778f, 221.5f, 778f, 294f)
                quadTo(778f, 326.67f, 766.5f, 355.83f)
                quadTo(755f, 385f, 735f, 408f)
                lineTo(604f, 408f)
                quadTo(651.88f, 408f, 684.94f, 374.92f)
                quadTo(718f, 341.83f, 718f, 293.92f)
                quadTo(718f, 246f, 684.94f, 213f)
                quadTo(651.88f, 180f, 604f, 180f)
                quadTo(583f, 180f, 563.5f, 188f)
                quadTo(544f, 196f, 528f, 210f)
                lineTo(480f, 253f)
                close()
                moveTo(120f, 880f)
                lineTo(120f, 715f)
                quadTo(120f, 691f, 138f, 673f)
                quadTo(156f, 655f, 180f, 655f)
                lineTo(253f, 655f)
                lineTo(277f, 468f)
                lineTo(120f, 468f)
                lineTo(120f, 408f)
                lineTo(840f, 408f)
                lineTo(840f, 468f)
                lineTo(684f, 468f)
                lineTo(708f, 655f)
                lineTo(780f, 655f)
                quadTo(804f, 655f, 822f, 673f)
                quadTo(840f, 691f, 840f, 715f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 715f)
                lineTo(180f, 715f)
                lineTo(180f, 820f)
                close()
                moveTo(313f, 655f)
                lineTo(647f, 655f)
                lineTo(623f, 468f)
                lineTo(337f, 468f)
                lineTo(313f, 655f)
                close()
                moveTo(480f, 820f)
                close()
                moveTo(480f, 468f)
                close()
            }
        }.build()
        return _ChessKing!!
    }

@Suppress("ObjectPropertyName")
private var _ChessKing: ImageVector? = null
