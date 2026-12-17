package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.UsbOff: ImageVector
    get() {
        if (_UsbOff != null) {
            return _UsbOff!!
        }
        _UsbOff = ImageVector.Builder(
            name = "UsbOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(542f, 628f)
                lineTo(510f, 628f)
                lineTo(510f, 739f)
                quadTo(529.95f, 749f, 540.97f, 767.5f)
                quadTo(552f, 786f, 552f, 808f)
                quadTo(552f, 837.7f, 530.79f, 858.85f)
                quadTo(509.58f, 880f, 479.79f, 880f)
                quadTo(450f, 880f, 429f, 858.85f)
                quadTo(408f, 837.7f, 408f, 808f)
                quadTo(408f, 786.26f, 419f, 767.63f)
                quadTo(430f, 749f, 450f, 739f)
                lineTo(450f, 628f)
                lineTo(302f, 628f)
                quadTo(277.25f, 628f, 259.63f, 610.37f)
                quadTo(242f, 592.75f, 242f, 568f)
                lineTo(242f, 459f)
                quadTo(222f, 450f, 211f, 432f)
                quadTo(200f, 414f, 200f, 392f)
                quadTo(200f, 371f, 210.5f, 353f)
                quadTo(221f, 335f, 240f, 326f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(698f, 612f)
                lineTo(658f, 572f)
                lineTo(658f, 464f)
                lineTo(616f, 464f)
                lineTo(616f, 320f)
                lineTo(760f, 320f)
                lineTo(760f, 464f)
                lineTo(718f, 464f)
                lineTo(718f, 568f)
                quadTo(718f, 581f, 712.5f, 592.5f)
                quadTo(707f, 604f, 698f, 612f)
                close()
                moveTo(302f, 568f)
                lineTo(450f, 568f)
                lineTo(450f, 536f)
                lineTo(338f, 424f)
                quadTo(333f, 436f, 323.5f, 445f)
                quadTo(314f, 454f, 302f, 459f)
                lineTo(302f, 568f)
                close()
                moveTo(510f, 424f)
                lineTo(450f, 364f)
                lineTo(450f, 228f)
                lineTo(370f, 228f)
                lineTo(480f, 79f)
                lineTo(590f, 228f)
                lineTo(510f, 228f)
                lineTo(510f, 424f)
                close()
            }
        }.build()
        return _UsbOff!!
    }

@Suppress("ObjectPropertyName")
private var _UsbOff: ImageVector? = null
