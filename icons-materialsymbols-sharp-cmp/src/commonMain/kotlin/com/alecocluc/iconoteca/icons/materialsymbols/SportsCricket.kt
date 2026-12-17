package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SportsCricket: ImageVector
    get() {
        if (_SportsCricket != null) {
            return _SportsCricket!!
        }
        _SportsCricket = ImageVector.Builder(
            name = "SportsCricket",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(454f, 695f)
                lineTo(67f, 309f)
                lineTo(219f, 157f)
                lineTo(605f, 544f)
                lineTo(454f, 695f)
                close()
                moveTo(454f, 611f)
                lineTo(520f, 545f)
                lineTo(218f, 243f)
                lineTo(152f, 309f)
                lineTo(454f, 611f)
                close()
                moveTo(749f, 876f)
                lineTo(573f, 700f)
                lineTo(617f, 656f)
                lineTo(793f, 832f)
                lineTo(749f, 876f)
                close()
                moveTo(658.5f, 302.5f)
                quadTo(621f, 265f, 621f, 210f)
                quadTo(621f, 155f, 658.5f, 117.5f)
                quadTo(696f, 80f, 751f, 80f)
                quadTo(806f, 80f, 843.5f, 117.5f)
                quadTo(881f, 155f, 881f, 210f)
                quadTo(881f, 265f, 843.5f, 302.5f)
                quadTo(806f, 340f, 751f, 340f)
                quadTo(696f, 340f, 658.5f, 302.5f)
                close()
                moveTo(800.5f, 259.62f)
                quadTo(821f, 239.24f, 821f, 210.12f)
                quadTo(821f, 181f, 800.62f, 160.5f)
                quadTo(780.24f, 140f, 751.12f, 140f)
                quadTo(722f, 140f, 701.5f, 160.38f)
                quadTo(681f, 180.76f, 681f, 209.88f)
                quadTo(681f, 239f, 701.38f, 259.5f)
                quadTo(721.76f, 280f, 750.88f, 280f)
                quadTo(780f, 280f, 800.5f, 259.62f)
                close()
                moveTo(751f, 210f)
                close()
                moveTo(336f, 427f)
                close()
            }
        }.build()
        return _SportsCricket!!
    }

@Suppress("ObjectPropertyName")
private var _SportsCricket: ImageVector? = null
