package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Mic: ImageVector
    get() {
        if (_Mic != null) {
            return _Mic!!
        }
        _Mic = ImageVector.Builder(
            name = "Mic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(408f, 506.08f)
                quadTo(379f, 475.17f, 379f, 431f)
                lineTo(379f, 180f)
                quadTo(379f, 138.33f, 408.44f, 109.17f)
                quadTo(437.88f, 80f, 479.94f, 80f)
                quadTo(522f, 80f, 551.5f, 109.17f)
                quadTo(581f, 138.33f, 581f, 180f)
                lineTo(581f, 431f)
                quadTo(581f, 475.17f, 552f, 506.08f)
                quadTo(523f, 537f, 480f, 537f)
                quadTo(437f, 537f, 408f, 506.08f)
                close()
                moveTo(480f, 309f)
                close()
                moveTo(450f, 810f)
                lineTo(450f, 704f)
                quadTo(354f, 693f, 283.5f, 626.5f)
                quadTo(213f, 560f, 202f, 462f)
                quadTo(200f, 449.15f, 208.59f, 440.07f)
                quadTo(217.19f, 431f, 230.09f, 431f)
                quadTo(243f, 431f, 251.5f, 440f)
                quadTo(260f, 449f, 262f, 462f)
                quadTo(274f, 543f, 336.71f, 594.5f)
                quadTo(399.42f, 646f, 479.65f, 646f)
                quadTo(561f, 646f, 623.5f, 594.5f)
                quadTo(686f, 543f, 698f, 462f)
                quadTo(700f, 449f, 708.68f, 440f)
                quadTo(717.35f, 431f, 730.18f, 431f)
                quadTo(743f, 431f, 751.5f, 440.07f)
                quadTo(760f, 449.15f, 758f, 462f)
                quadTo(747f, 559f, 677f, 626f)
                quadTo(607f, 693f, 510f, 704f)
                lineTo(510f, 810f)
                quadTo(510f, 822.75f, 501.32f, 831.37f)
                quadTo(492.65f, 840f, 479.82f, 840f)
                quadTo(467f, 840f, 458.5f, 831.37f)
                quadTo(450f, 822.75f, 450f, 810f)
                close()
                moveTo(509.5f, 463.5f)
                quadTo(521f, 450f, 521f, 431f)
                lineTo(521f, 180f)
                quadTo(521f, 163f, 509.21f, 151.5f)
                quadTo(497.42f, 140f, 480f, 140f)
                quadTo(462.58f, 140f, 450.79f, 151.5f)
                quadTo(439f, 163f, 439f, 180f)
                lineTo(439f, 431f)
                quadTo(439f, 450f, 450.5f, 463.5f)
                quadTo(462f, 477f, 480f, 477f)
                quadTo(498f, 477f, 509.5f, 463.5f)
                close()
            }
        }.build()
        return _Mic!!
    }

@Suppress("ObjectPropertyName")
private var _Mic: ImageVector? = null
