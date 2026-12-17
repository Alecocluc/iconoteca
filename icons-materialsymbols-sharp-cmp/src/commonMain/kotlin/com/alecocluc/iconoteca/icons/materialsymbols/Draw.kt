package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Draw: ImageVector
    get() {
        if (_Draw != null) {
            return _Draw!!
        }
        _Draw = ImageVector.Builder(
            name = "Draw",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 712f)
                lineTo(778f, 94f)
                lineTo(906f, 222f)
                lineTo(288f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(264f, 780f)
                lineTo(710f, 334f)
                lineTo(688f, 312f)
                lineTo(666f, 290f)
                lineTo(220f, 736f)
                lineTo(220f, 780f)
                close()
                moveTo(821f, 223f)
                lineTo(777f, 179f)
                lineTo(821f, 223f)
                close()
                moveTo(688f, 312f)
                lineTo(666f, 290f)
                lineTo(710f, 334f)
                lineTo(688f, 312f)
                close()
                moveTo(760f, 700f)
                quadTo(760f, 660f, 730.5f, 626.5f)
                quadTo(701f, 593f, 638f, 574f)
                lineTo(591f, 621f)
                quadTo(641f, 633f, 670.5f, 655f)
                quadTo(700f, 677f, 700f, 700f)
                quadTo(700f, 732f, 655.5f, 756f)
                quadTo(611f, 780f, 530f, 780f)
                lineTo(530f, 840f)
                quadTo(631f, 840f, 695.5f, 803.5f)
                quadTo(760f, 767f, 760f, 700f)
                close()
                moveTo(240f, 546f)
                lineTo(288f, 498f)
                quadTo(234f, 485f, 207f, 470.5f)
                quadTo(180f, 456f, 180f, 440f)
                quadTo(180f, 423f, 203.5f, 408f)
                quadTo(227f, 393f, 290f, 370f)
                quadTo(368f, 341f, 399f, 312.5f)
                quadTo(430f, 284f, 430f, 241f)
                quadTo(430f, 184f, 393f, 152f)
                quadTo(356f, 120f, 290f, 120f)
                quadTo(246f, 120f, 203f, 140.5f)
                quadTo(160f, 161f, 133f, 195f)
                lineTo(175f, 234f)
                quadTo(198f, 211f, 231f, 195.5f)
                quadTo(264f, 180f, 290f, 180f)
                quadTo(329f, 180f, 349.5f, 195.5f)
                quadTo(370f, 211f, 370f, 241f)
                quadTo(370f, 263f, 349.5f, 277.5f)
                quadTo(329f, 292f, 266f, 315f)
                quadTo(184f, 345f, 152f, 372f)
                quadTo(120f, 399f, 120f, 440f)
                quadTo(120f, 477f, 152f, 505f)
                quadTo(184f, 533f, 240f, 546f)
                close()
            }
        }.build()
        return _Draw!!
    }

@Suppress("ObjectPropertyName")
private var _Draw: ImageVector? = null
