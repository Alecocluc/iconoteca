package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Usb: ImageVector
    get() {
        if (_Usb != null) {
            return _Usb!!
        }
        _Usb = ImageVector.Builder(
            name = "Usb",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(428f, 860f)
                quadTo(408f, 840f, 408f, 808f)
                quadTo(408f, 786f, 419f, 768f)
                quadTo(430f, 750f, 450f, 739f)
                lineTo(450f, 628f)
                lineTo(302f, 628f)
                quadTo(278f, 628f, 260f, 610f)
                quadTo(242f, 592f, 242f, 568f)
                lineTo(242f, 459f)
                quadTo(222f, 450f, 211f, 432.5f)
                quadTo(200f, 415f, 200f, 392f)
                quadTo(200f, 360f, 220f, 340f)
                quadTo(240f, 320f, 272f, 320f)
                quadTo(304f, 320f, 324f, 340f)
                quadTo(344f, 360f, 344f, 392f)
                quadTo(344f, 415f, 333f, 432.5f)
                quadTo(322f, 450f, 302f, 459f)
                lineTo(302f, 568f)
                lineTo(450f, 568f)
                lineTo(450f, 228f)
                lineTo(400f, 228f)
                quadTo(391f, 228f, 387f, 220f)
                quadTo(383f, 212f, 388f, 204f)
                lineTo(468f, 95f)
                quadTo(473f, 89f, 480f, 89f)
                quadTo(487f, 89f, 492f, 95f)
                lineTo(572f, 204f)
                quadTo(577f, 212f, 573f, 220f)
                quadTo(569f, 228f, 560f, 228f)
                lineTo(510f, 228f)
                lineTo(510f, 568f)
                lineTo(658f, 568f)
                lineTo(658f, 464f)
                lineTo(631f, 464f)
                quadTo(625f, 464f, 620.5f, 459.5f)
                quadTo(616f, 455f, 616f, 449f)
                lineTo(616f, 335f)
                quadTo(616f, 329f, 620.5f, 324.5f)
                quadTo(625f, 320f, 631f, 320f)
                lineTo(745f, 320f)
                quadTo(751f, 320f, 755.5f, 324.5f)
                quadTo(760f, 329f, 760f, 335f)
                lineTo(760f, 449f)
                quadTo(760f, 455f, 755.5f, 459.5f)
                quadTo(751f, 464f, 745f, 464f)
                lineTo(718f, 464f)
                lineTo(718f, 568f)
                quadTo(718f, 592f, 700f, 610f)
                quadTo(682f, 628f, 658f, 628f)
                lineTo(510f, 628f)
                lineTo(510f, 739f)
                quadTo(530f, 750f, 541f, 769f)
                quadTo(552f, 788f, 552f, 808f)
                quadTo(552f, 840f, 532f, 860f)
                quadTo(512f, 880f, 480f, 880f)
                quadTo(448f, 880f, 428f, 860f)
                close()
            }
        }.build()
        return _Usb!!
    }

@Suppress("ObjectPropertyName")
private var _Usb: ImageVector? = null
