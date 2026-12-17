package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ChessKing2: ImageVector
    get() {
        if (_ChessKing2 != null) {
            return _ChessKing2!!
        }
        _ChessKing2 = ImageVector.Builder(
            name = "ChessKing2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 880f)
                lineTo(510f, 551f)
                quadTo(510f, 528f, 515.5f, 506.5f)
                quadTo(521f, 485f, 537f, 468f)
                quadTo(581f, 422f, 640.04f, 395.5f)
                quadTo(699.08f, 369f, 767f, 369f)
                quadTo(830.11f, 369f, 875.06f, 413.94f)
                quadTo(920f, 458.89f, 920f, 522f)
                lineTo(920f, 727f)
                quadTo(920f, 790.11f, 875.06f, 835.06f)
                quadTo(830.11f, 880f, 767f, 880f)
                lineTo(510f, 880f)
                close()
                moveTo(193f, 880f)
                quadTo(129.89f, 880f, 84.94f, 835.06f)
                quadTo(40f, 790.11f, 40f, 727f)
                lineTo(40f, 522f)
                quadTo(40f, 458.89f, 84.94f, 413.94f)
                quadTo(129.89f, 369f, 193f, 369f)
                quadTo(262.28f, 369f, 322.64f, 396.5f)
                quadTo(383f, 424f, 427f, 472.28f)
                quadTo(441f, 488f, 445.5f, 508.64f)
                quadTo(450f, 529.28f, 450f, 551f)
                lineTo(450f, 880f)
                lineTo(193f, 880f)
                close()
                moveTo(450f, 290f)
                lineTo(450f, 224f)
                lineTo(357f, 224f)
                quadTo(344.25f, 224f, 335.63f, 215.32f)
                quadTo(327f, 206.65f, 327f, 193.82f)
                quadTo(327f, 181f, 335.63f, 172.5f)
                quadTo(344.25f, 164f, 357f, 164f)
                lineTo(450f, 164f)
                lineTo(450f, 70f)
                quadTo(450f, 57.25f, 458.68f, 48.62f)
                quadTo(467.35f, 40f, 480.18f, 40f)
                quadTo(493f, 40f, 501.5f, 48.62f)
                quadTo(510f, 57.25f, 510f, 70f)
                lineTo(510f, 164f)
                lineTo(603f, 164f)
                quadTo(615.75f, 164f, 624.38f, 172.68f)
                quadTo(633f, 181.35f, 633f, 194.18f)
                quadTo(633f, 207f, 624.38f, 215.5f)
                quadTo(615.75f, 224f, 603f, 224f)
                lineTo(510f, 224f)
                lineTo(510f, 290f)
                quadTo(538f, 295f, 561f, 310f)
                quadTo(584f, 325f, 601f, 347f)
                quadTo(568f, 364f, 538.5f, 386f)
                quadTo(509f, 408f, 480f, 436f)
                quadTo(451f, 408f, 421.5f, 386.5f)
                quadTo(392f, 365f, 359f, 348f)
                quadTo(376f, 326f, 399f, 311f)
                quadTo(422f, 296f, 450f, 290f)
                close()
            }
        }.build()
        return _ChessKing2!!
    }

@Suppress("ObjectPropertyName")
private var _ChessKing2: ImageVector? = null
