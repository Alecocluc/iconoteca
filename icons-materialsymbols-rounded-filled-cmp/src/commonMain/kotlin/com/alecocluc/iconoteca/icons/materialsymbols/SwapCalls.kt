package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SwapCalls: ImageVector
    get() {
        if (_SwapCalls != null) {
            return _SwapCalls!!
        }
        _SwapCalls = ImageVector.Builder(
            name = "SwapCalls",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 640f)
                lineTo(200f, 315f)
                quadTo(200f, 250f, 245f, 205f)
                quadTo(290f, 160f, 355f, 160f)
                quadTo(420f, 160f, 465f, 205f)
                quadTo(510f, 250f, 510f, 315f)
                lineTo(510f, 604f)
                quadTo(510f, 643f, 538f, 671f)
                quadTo(566f, 699f, 605f, 699f)
                quadTo(644f, 699f, 672f, 671f)
                quadTo(700f, 643f, 700f, 604f)
                lineTo(700f, 280f)
                lineTo(647f, 333f)
                quadTo(638f, 342f, 625f, 342f)
                quadTo(612f, 342f, 603f, 333f)
                quadTo(594f, 324f, 594f, 310.5f)
                quadTo(594f, 297f, 603f, 288f)
                lineTo(709f, 181f)
                quadTo(714f, 176f, 719f, 174f)
                quadTo(724f, 172f, 730f, 172f)
                quadTo(736f, 172f, 741f, 174f)
                quadTo(746f, 176f, 751f, 181f)
                lineTo(858f, 288f)
                quadTo(867f, 297f, 867f, 310f)
                quadTo(867f, 323f, 858f, 332f)
                quadTo(849f, 341f, 835.5f, 341f)
                quadTo(822f, 341f, 813f, 332f)
                lineTo(760f, 280f)
                lineTo(760f, 604f)
                quadTo(760f, 669f, 715f, 714f)
                quadTo(670f, 759f, 605f, 759f)
                quadTo(540f, 759f, 495f, 714f)
                quadTo(450f, 669f, 450f, 604f)
                lineTo(450f, 315f)
                quadTo(450f, 276f, 422f, 248f)
                quadTo(394f, 220f, 355f, 220f)
                quadTo(316f, 220f, 288f, 248f)
                quadTo(260f, 276f, 260f, 315f)
                lineTo(260f, 640f)
                lineTo(313f, 587f)
                quadTo(322f, 578f, 335.5f, 578f)
                quadTo(349f, 578f, 358f, 587f)
                quadTo(367f, 596f, 367f, 609.5f)
                quadTo(367f, 623f, 358f, 632f)
                lineTo(251f, 739f)
                quadTo(246f, 744f, 241f, 746f)
                quadTo(236f, 748f, 230f, 748f)
                quadTo(224f, 748f, 219f, 746f)
                quadTo(214f, 744f, 209f, 739f)
                lineTo(102f, 632f)
                quadTo(93f, 623f, 93.5f, 609.5f)
                quadTo(94f, 596f, 103f, 587f)
                quadTo(112f, 578f, 125.5f, 578f)
                quadTo(139f, 578f, 148f, 587f)
                lineTo(200f, 640f)
                close()
            }
        }.build()
        return _SwapCalls!!
    }

@Suppress("ObjectPropertyName")
private var _SwapCalls: ImageVector? = null
