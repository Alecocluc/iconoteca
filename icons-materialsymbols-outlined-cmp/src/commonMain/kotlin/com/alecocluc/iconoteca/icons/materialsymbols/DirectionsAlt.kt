package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DirectionsAlt: ImageVector
    get() {
        if (_DirectionsAlt != null) {
            return _DirectionsAlt!!
        }
        _DirectionsAlt = ImageVector.Builder(
            name = "DirectionsAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479.95f, 883f)
                quadTo(468f, 883f, 456.5f, 879f)
                quadTo(445f, 875f, 437f, 867f)
                lineTo(93f, 523f)
                quadTo(85f, 515f, 81f, 503.45f)
                quadTo(77f, 491.9f, 77f, 479.95f)
                quadTo(77f, 468f, 81f, 456.5f)
                quadTo(85f, 445f, 93f, 437f)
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
                lineTo(523f, 867f)
                quadTo(515f, 875f, 503.45f, 879f)
                quadTo(491.9f, 883f, 479.95f, 883f)
                close()
                moveTo(308f, 652f)
                lineTo(480f, 824f)
                lineTo(824f, 480f)
                lineTo(480f, 136f)
                lineTo(136f, 480f)
                lineTo(308f, 652f)
                close()
                moveTo(480f, 677f)
                lineTo(677f, 480f)
                lineTo(480f, 283f)
                lineTo(437f, 326f)
                lineTo(561f, 450f)
                lineTo(283f, 450f)
                lineTo(283f, 510f)
                lineTo(561f, 510f)
                lineTo(437f, 634f)
                lineTo(480f, 677f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _DirectionsAlt!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsAlt: ImageVector? = null
