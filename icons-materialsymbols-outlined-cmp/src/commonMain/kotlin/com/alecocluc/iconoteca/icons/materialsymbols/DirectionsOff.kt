package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DirectionsOff: ImageVector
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
                quadTo(515f, 875f, 503.45f, 879f)
                quadTo(491.9f, 883f, 479.95f, 883f)
                quadTo(468f, 883f, 456.5f, 879f)
                quadTo(445f, 875f, 437f, 867f)
                lineTo(93f, 523f)
                quadTo(85f, 515f, 81f, 503.45f)
                quadTo(77f, 491.9f, 77f, 479.95f)
                quadTo(77f, 468f, 81f, 456.5f)
                quadTo(85f, 445f, 93f, 437f)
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
                lineTo(437f, 93f)
                quadTo(445f, 85f, 456.55f, 81f)
                quadTo(468.1f, 77f, 480.05f, 77f)
                quadTo(492f, 77f, 503.5f, 81f)
                quadTo(515f, 85f, 523f, 93f)
                lineTo(867f, 437f)
                quadTo(875f, 445f, 879f, 456.55f)
                quadTo(883f, 468.1f, 883f, 480.05f)
                quadTo(883f, 492f, 879f, 503.5f)
                quadTo(875f, 515f, 867f, 523f)
                lineTo(738f, 652f)
                close()
                moveTo(523f, 437f)
                close()
                moveTo(437f, 523f)
                close()
                moveTo(320f, 600f)
                lineTo(320f, 440f)
                quadTo(320f, 427.25f, 328.63f, 418.62f)
                quadTo(337.25f, 410f, 350f, 410f)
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
