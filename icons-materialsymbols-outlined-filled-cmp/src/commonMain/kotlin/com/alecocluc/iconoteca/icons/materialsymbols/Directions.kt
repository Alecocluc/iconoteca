package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Directions: ImageVector
    get() {
        if (_Directions != null) {
            return _Directions!!
        }
        _Directions = ImageVector.Builder(
            name = "Directions",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 600f)
                lineTo(380f, 600f)
                lineTo(380f, 470f)
                lineTo(564f, 470f)
                lineTo(564f, 555f)
                lineTo(680f, 440f)
                lineTo(564f, 324f)
                lineTo(564f, 410f)
                lineTo(350f, 410f)
                quadTo(337f, 410f, 328.5f, 418.5f)
                quadTo(320f, 427f, 320f, 440f)
                lineTo(320f, 600f)
                close()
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
            }
        }.build()
        return _Directions!!
    }

@Suppress("ObjectPropertyName")
private var _Directions: ImageVector? = null
