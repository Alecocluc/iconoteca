package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DirectionsOff: ImageVector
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
                lineTo(480f, 910f)
                lineTo(50f, 480f)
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
                lineTo(480f, 50f)
                lineTo(910f, 480f)
                lineTo(738f, 652f)
                close()
            }
        }.build()
        return _DirectionsOff!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsOff: ImageVector? = null
