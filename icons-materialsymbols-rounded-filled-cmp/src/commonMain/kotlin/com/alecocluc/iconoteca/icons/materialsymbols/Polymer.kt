package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Polymer: ImageVector
    get() {
        if (_Polymer != null) {
            return _Polymer!!
        }
        _Polymer = ImageVector.Builder(
            name = "Polymer",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 800f)
                lineTo(233f, 800f)
                quadTo(216f, 800f, 202.5f, 791.5f)
                quadTo(189f, 783f, 181f, 769f)
                lineTo(36f, 509f)
                quadTo(28f, 495f, 28f, 480f)
                quadTo(28f, 465f, 36f, 451f)
                lineTo(187f, 183f)
                quadTo(193f, 172f, 204f, 166f)
                quadTo(215f, 160f, 227f, 160f)
                lineTo(298f, 160f)
                quadTo(311f, 160f, 317f, 171f)
                quadTo(323f, 182f, 317f, 193f)
                lineTo(158f, 480f)
                lineTo(278f, 696f)
                lineTo(589f, 189f)
                quadTo(597f, 175f, 611f, 167.5f)
                quadTo(625f, 160f, 641f, 160f)
                lineTo(724f, 160f)
                quadTo(741f, 160f, 754.5f, 168f)
                quadTo(768f, 176f, 776f, 190f)
                lineTo(923f, 451f)
                quadTo(931f, 465f, 931f, 480f)
                quadTo(931f, 495f, 923f, 509f)
                lineTo(773f, 777f)
                quadTo(767f, 788f, 756f, 794f)
                quadTo(745f, 800f, 733f, 800f)
                lineTo(662f, 800f)
                quadTo(649f, 800f, 643f, 789f)
                quadTo(637f, 778f, 643f, 767f)
                lineTo(802f, 480f)
                lineTo(681f, 266f)
                lineTo(372f, 771f)
                quadTo(364f, 785f, 350f, 792.5f)
                quadTo(336f, 800f, 320f, 800f)
                close()
            }
        }.build()
        return _Polymer!!
    }

@Suppress("ObjectPropertyName")
private var _Polymer: ImageVector? = null
