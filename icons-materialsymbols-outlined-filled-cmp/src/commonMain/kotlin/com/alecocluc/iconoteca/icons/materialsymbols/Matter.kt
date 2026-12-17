package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Matter: ImageVector
    get() {
        if (_Matter != null) {
            return _Matter!!
        }
        _Matter = ImageVector.Builder(
            name = "Matter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(367f, 376.5f)
                quadTo(314f, 355f, 272f, 318f)
                lineTo(327f, 285f)
                quadTo(351f, 303f, 382f, 316.5f)
                quadTo(413f, 330f, 450f, 336f)
                lineTo(450f, 118f)
                lineTo(480f, 100f)
                lineTo(510f, 118f)
                lineTo(510f, 336f)
                quadTo(546f, 330f, 577.5f, 316.5f)
                quadTo(609f, 303f, 633f, 285f)
                lineTo(688f, 318f)
                quadTo(646f, 355f, 593f, 376.5f)
                quadTo(540f, 398f, 480f, 398f)
                quadTo(420f, 398f, 367f, 376.5f)
                close()
                moveTo(414f, 795f)
                lineTo(358f, 765f)
                quadTo(359f, 757f, 359.5f, 750f)
                quadTo(360f, 743f, 360f, 735f)
                quadTo(360f, 711f, 354.5f, 684.5f)
                quadTo(349f, 658f, 339f, 632f)
                lineTo(151f, 746f)
                lineTo(120f, 729f)
                lineTo(120f, 694f)
                lineTo(307f, 581f)
                quadTo(284f, 554f, 256.5f, 533.5f)
                quadTo(229f, 513f, 200f, 502f)
                lineTo(200f, 438f)
                quadTo(296f, 467f, 358f, 548.5f)
                quadTo(420f, 630f, 420f, 735f)
                quadTo(420f, 751f, 418.5f, 766f)
                quadTo(417f, 781f, 414f, 795f)
                close()
                moveTo(546f, 795f)
                quadTo(543f, 781f, 541.5f, 766f)
                quadTo(540f, 751f, 540f, 735f)
                quadTo(540f, 630f, 602f, 548.5f)
                quadTo(664f, 467f, 760f, 438f)
                lineTo(760f, 502f)
                quadTo(731f, 513f, 703.5f, 533.5f)
                quadTo(676f, 554f, 653f, 581f)
                lineTo(840f, 694f)
                lineTo(840f, 729f)
                lineTo(809f, 746f)
                lineTo(621f, 632f)
                quadTo(611f, 658f, 605.5f, 684.5f)
                quadTo(600f, 711f, 600f, 735f)
                quadTo(600f, 743f, 600.5f, 750f)
                quadTo(601f, 757f, 602f, 765f)
                lineTo(546f, 795f)
                close()
            }
        }.build()
        return _Matter!!
    }

@Suppress("ObjectPropertyName")
private var _Matter: ImageVector? = null
