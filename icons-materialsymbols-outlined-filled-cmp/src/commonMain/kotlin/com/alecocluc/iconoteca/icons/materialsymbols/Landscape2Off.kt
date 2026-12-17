package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Landscape2Off: ImageVector
    get() {
        if (_Landscape2Off != null) {
            return _Landscape2Off!!
        }
        _Landscape2Off = ImageVector.Builder(
            name = "Landscape2Off",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(842f, 928f)
                lineTo(33f, 119f)
                lineTo(76f, 76f)
                lineTo(885f, 885f)
                lineTo(842f, 928f)
                close()
                moveTo(229f, 386f)
                quadTo(182f, 386f, 149f, 353f)
                quadTo(116f, 320f, 116f, 273f)
                quadTo(116f, 241f, 132.5f, 215f)
                quadTo(149f, 189f, 175f, 175f)
                lineTo(328f, 328f)
                quadTo(314f, 354f, 287.5f, 370f)
                quadTo(261f, 386f, 229f, 386f)
                close()
                moveTo(931f, 845f)
                lineTo(449f, 363f)
                lineTo(467f, 303f)
                quadTo(481f, 258f, 519f, 230f)
                quadTo(557f, 202f, 604f, 202f)
                quadTo(651f, 202f, 688.5f, 229f)
                quadTo(726f, 256f, 741f, 301f)
                lineTo(931f, 845f)
                close()
                moveTo(46f, 800f)
                lineTo(191f, 511f)
                quadTo(199f, 496f, 213.5f, 487f)
                quadTo(228f, 478f, 245f, 478f)
                quadTo(263f, 478f, 277.5f, 488f)
                quadTo(292f, 498f, 300f, 515f)
                lineTo(337f, 603f)
                quadTo(343f, 616f, 358.5f, 615f)
                quadTo(374f, 614f, 378f, 601f)
                lineTo(429f, 429f)
                lineTo(800f, 800f)
                lineTo(46f, 800f)
                close()
            }
        }.build()
        return _Landscape2Off!!
    }

@Suppress("ObjectPropertyName")
private var _Landscape2Off: ImageVector? = null
