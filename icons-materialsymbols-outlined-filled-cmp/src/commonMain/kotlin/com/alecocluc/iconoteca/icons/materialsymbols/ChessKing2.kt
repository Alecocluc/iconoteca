package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChessKing2: ImageVector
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
                quadTo(581f, 422f, 640f, 395.5f)
                quadTo(699f, 369f, 767f, 369f)
                quadTo(830f, 369f, 875f, 414f)
                quadTo(920f, 459f, 920f, 522f)
                lineTo(920f, 727f)
                quadTo(920f, 790f, 875f, 835f)
                quadTo(830f, 880f, 767f, 880f)
                lineTo(510f, 880f)
                close()
                moveTo(193f, 880f)
                quadTo(130f, 880f, 85f, 835f)
                quadTo(40f, 790f, 40f, 727f)
                lineTo(40f, 522f)
                quadTo(40f, 459f, 85f, 414f)
                quadTo(130f, 369f, 193f, 369f)
                quadTo(262f, 369f, 322.5f, 396.5f)
                quadTo(383f, 424f, 427f, 472f)
                quadTo(441f, 488f, 445.5f, 508.5f)
                quadTo(450f, 529f, 450f, 551f)
                lineTo(450f, 880f)
                lineTo(193f, 880f)
                close()
                moveTo(480f, 436f)
                quadTo(451f, 408f, 421.5f, 386.5f)
                quadTo(392f, 365f, 359f, 348f)
                quadTo(376f, 326f, 399f, 311f)
                quadTo(422f, 296f, 450f, 290f)
                lineTo(450f, 224f)
                lineTo(327f, 224f)
                lineTo(327f, 164f)
                lineTo(450f, 164f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 164f)
                lineTo(633f, 164f)
                lineTo(633f, 224f)
                lineTo(510f, 224f)
                lineTo(510f, 290f)
                quadTo(538f, 295f, 561f, 310f)
                quadTo(584f, 325f, 601f, 347f)
                quadTo(568f, 364f, 538.5f, 386f)
                quadTo(509f, 408f, 480f, 436f)
                close()
            }
        }.build()
        return _ChessKing2!!
    }

@Suppress("ObjectPropertyName")
private var _ChessKing2: ImageVector? = null
