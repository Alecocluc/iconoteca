package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ChessKnight: ImageVector
    get() {
        if (_ChessKnight != null) {
            return _ChessKnight!!
        }
        _ChessKnight = ImageVector.Builder(
            name = "ChessKnight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261f, 881f)
                quadTo(235f, 881f, 218f, 863.37f)
                quadTo(201f, 845.75f, 201f, 821f)
                lineTo(201f, 721f)
                quadTo(201f, 703.51f, 210f, 689.44f)
                quadTo(219f, 675.37f, 234f, 667f)
                lineTo(450f, 560f)
                lineTo(450f, 462f)
                lineTo(289f, 542f)
                quadTo(278f, 547f, 265.93f, 550f)
                quadTo(253.86f, 553f, 241.79f, 553f)
                quadTo(213f, 553f, 187.22f, 537.96f)
                quadTo(161.44f, 522.92f, 147.38f, 494.72f)
                quadTo(134f, 469.34f, 136f, 440.67f)
                quadTo(138f, 412f, 154f, 389f)
                lineTo(287f, 192f)
                lineTo(243f, 127f)
                quadTo(232f, 112f, 241f, 96f)
                quadTo(250f, 80f, 268f, 80f)
                lineTo(439f, 80f)
                quadTo(573f, 80f, 666.5f, 172.42f)
                quadTo(760f, 264.84f, 760f, 398f)
                lineTo(760f, 821f)
                quadTo(760f, 845.75f, 742.38f, 863.37f)
                quadTo(724.75f, 881f, 700f, 881f)
                lineTo(261f, 881f)
                close()
                moveTo(261f, 821f)
                lineTo(700f, 821f)
                lineTo(700f, 398f)
                quadTo(700f, 290.5f, 623.88f, 215.25f)
                quadTo(547.75f, 140f, 439f, 140f)
                lineTo(324f, 140f)
                lineTo(348f, 175f)
                quadTo(353f, 182.65f, 353f, 191.82f)
                quadTo(353f, 201f, 348f, 209f)
                lineTo(204f, 423f)
                quadTo(197f, 433f, 196.5f, 444.9f)
                quadTo(196f, 456.8f, 201f, 468f)
                quadTo(208f, 482f, 220f, 487.5f)
                quadTo(232f, 493f, 242f, 493f)
                quadTo(249f, 493f, 263f, 488f)
                lineTo(468f, 386f)
                quadTo(483f, 378f, 497f, 386.75f)
                quadTo(511f, 395.5f, 511f, 413f)
                lineTo(511f, 560f)
                quadTo(511f, 577.49f, 502f, 591.56f)
                quadTo(493f, 605.63f, 478f, 614f)
                lineTo(261f, 721f)
                lineTo(261f, 821f)
                close()
                moveTo(450f, 462f)
                close()
            }
        }.build()
        return _ChessKnight!!
    }

@Suppress("ObjectPropertyName")
private var _ChessKnight: ImageVector? = null
