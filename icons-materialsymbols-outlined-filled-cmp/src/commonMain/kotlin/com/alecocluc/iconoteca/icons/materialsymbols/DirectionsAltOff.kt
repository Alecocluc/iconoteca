package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DirectionsAltOff: ImageVector
    get() {
        if (_DirectionsAltOff != null) {
            return _DirectionsAltOff!!
        }
        _DirectionsAltOff = ImageVector.Builder(
            name = "DirectionsAltOff",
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
                quadTo(515f, 875f, 503.5f, 879f)
                quadTo(492f, 883f, 480f, 883f)
                quadTo(468f, 883f, 456.5f, 879f)
                quadTo(445f, 875f, 437f, 867f)
                lineTo(93f, 523f)
                quadTo(85f, 515f, 81f, 503.5f)
                quadTo(77f, 492f, 77f, 480f)
                quadTo(77f, 468f, 81f, 456.5f)
                quadTo(85f, 445f, 93f, 437f)
                lineTo(222f, 308f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(480f, 677f)
                lineTo(536f, 621f)
                lineTo(493f, 578f)
                lineTo(437f, 634f)
                lineTo(480f, 677f)
                close()
                moveTo(738f, 652f)
                lineTo(609f, 523f)
                lineTo(652f, 480f)
                lineTo(455f, 283f)
                lineTo(412f, 326f)
                lineTo(308f, 222f)
                lineTo(437f, 93f)
                quadTo(445f, 85f, 456.5f, 81f)
                quadTo(468f, 77f, 480f, 77f)
                quadTo(492f, 77f, 503.5f, 81f)
                quadTo(515f, 85f, 523f, 93f)
                lineTo(867f, 437f)
                quadTo(875f, 445f, 879f, 456.5f)
                quadTo(883f, 468f, 883f, 480f)
                quadTo(883f, 492f, 879f, 503.5f)
                quadTo(875f, 515f, 867f, 523f)
                lineTo(738f, 652f)
                close()
                moveTo(283f, 510f)
                lineTo(424f, 510f)
                lineTo(364f, 450f)
                lineTo(283f, 450f)
                lineTo(283f, 510f)
                close()
            }
        }.build()
        return _DirectionsAltOff!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsAltOff: ImageVector? = null
