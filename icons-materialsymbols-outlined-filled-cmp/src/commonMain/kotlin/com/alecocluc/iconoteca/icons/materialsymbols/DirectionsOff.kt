package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DirectionsOff: ImageVector
    get() {
        if (_DirectionsOff != null) {
            return _DirectionsOff!!
        }
        _DirectionsOff = ImageVector.Builder(
            name = "DirectionsOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(652f, 738f)
                lineTo(523f, 867f)
                quadTo(515f, 875f, 504f, 878.5f)
                quadTo(493f, 882f, 480f, 882f)
                quadTo(468f, 882f, 456.5f, 878.5f)
                quadTo(445f, 875f, 437f, 867f)
                lineTo(93f, 523f)
                quadTo(85f, 515f, 81.5f, 503.5f)
                quadTo(78f, 492f, 78f, 480f)
                quadTo(78f, 467f, 81.5f, 456f)
                quadTo(85f, 445f, 93f, 437f)
                lineTo(265f, 265f)
                lineTo(514f, 513f)
                lineTo(514f, 600f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(320f, 599f)
                lineTo(380f, 599f)
                lineTo(380f, 469f)
                lineTo(470f, 469f)
                lineTo(410f, 409f)
                lineTo(350f, 409f)
                quadTo(338f, 409f, 329f, 418f)
                quadTo(320f, 427f, 320f, 439f)
                lineTo(320f, 599f)
                close()
                moveTo(738f, 652f)
                lineTo(603f, 516f)
                lineTo(680f, 439f)
                lineTo(564f, 323f)
                lineTo(564f, 409f)
                lineTo(496f, 409f)
                lineTo(308f, 222f)
                lineTo(437f, 93f)
                quadTo(445f, 85f, 456.5f, 81f)
                quadTo(468f, 77f, 480f, 77f)
                quadTo(493f, 77f, 504f, 81f)
                quadTo(515f, 85f, 523f, 93f)
                lineTo(867f, 437f)
                quadTo(875f, 445f, 879f, 456f)
                quadTo(883f, 467f, 883f, 480f)
                quadTo(883f, 492f, 879f, 503.5f)
                quadTo(875f, 515f, 867f, 523f)
                lineTo(738f, 652f)
                close()
            }
        }.build()
        return _DirectionsOff!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsOff: ImageVector? = null
