package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DirectionsOff: ImageVector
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
                lineTo(222f, 308f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(609f, 695f)
                lineTo(265f, 351f)
                lineTo(136f, 480f)
                lineTo(480f, 824f)
                lineTo(609f, 695f)
                close()
                moveTo(738f, 652f)
                lineTo(695f, 609f)
                lineTo(824f, 480f)
                lineTo(480f, 136f)
                lineTo(351f, 265f)
                lineTo(308f, 222f)
                lineTo(480f, 50f)
                lineTo(910f, 480f)
                lineTo(738f, 652f)
                close()
                moveTo(511f, 424f)
                close()
                moveTo(437f, 523f)
                close()
                moveTo(320f, 600f)
                lineTo(320f, 410f)
                lineTo(410f, 410f)
                lineTo(470f, 470f)
                lineTo(380f, 470f)
                lineTo(380f, 600f)
                lineTo(320f, 600f)
                close()
                moveTo(603f, 517f)
                lineTo(680f, 440f)
                lineTo(564f, 324f)
                lineTo(564f, 410f)
                lineTo(496f, 410f)
                lineTo(603f, 517f)
                close()
            }
        }.build()
        return _DirectionsOff!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsOff: ImageVector? = null
