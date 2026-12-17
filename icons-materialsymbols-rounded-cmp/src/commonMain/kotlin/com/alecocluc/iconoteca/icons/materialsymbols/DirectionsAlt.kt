package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DirectionsAlt: ImageVector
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
                moveTo(480f, 883f)
                quadTo(468f, 883f, 456.5f, 879f)
                quadTo(445f, 875f, 437f, 867f)
                lineTo(93f, 523f)
                quadTo(85f, 515f, 81f, 503.5f)
                quadTo(77f, 492f, 77f, 480f)
                quadTo(77f, 468f, 81f, 456.5f)
                quadTo(85f, 445f, 93f, 437f)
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
                lineTo(523f, 867f)
                quadTo(515f, 875f, 503.5f, 879f)
                quadTo(492f, 883f, 480f, 883f)
                close()
                moveTo(308f, 652f)
                lineTo(480f, 824f)
                lineTo(824f, 480f)
                lineTo(480f, 136f)
                lineTo(136f, 480f)
                lineTo(308f, 652f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(561f, 510f)
                lineTo(458f, 613f)
                quadTo(449f, 622f, 449.5f, 634f)
                quadTo(450f, 646f, 459f, 655f)
                quadTo(468f, 664f, 480.5f, 664f)
                quadTo(493f, 664f, 502f, 655f)
                lineTo(656f, 501f)
                quadTo(665f, 492f, 665f, 480f)
                quadTo(665f, 468f, 656f, 459f)
                lineTo(501f, 304f)
                quadTo(492f, 295f, 480f, 295f)
                quadTo(468f, 295f, 459f, 304f)
                quadTo(450f, 313f, 450f, 325.5f)
                quadTo(450f, 338f, 459f, 347f)
                lineTo(561f, 450f)
                lineTo(313f, 450f)
                quadTo(300f, 450f, 291.5f, 458.5f)
                quadTo(283f, 467f, 283f, 480f)
                quadTo(283f, 493f, 291.5f, 501.5f)
                quadTo(300f, 510f, 313f, 510f)
                lineTo(561f, 510f)
                close()
            }
        }.build()
        return _DirectionsAlt!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsAlt: ImageVector? = null
