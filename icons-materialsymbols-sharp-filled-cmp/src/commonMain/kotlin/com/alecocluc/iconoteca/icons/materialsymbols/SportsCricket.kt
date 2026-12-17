package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SportsCricket: ImageVector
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
            }
        }.build()
        return _SportsCricket!!
    }

@Suppress("ObjectPropertyName")
private var _SportsCricket: ImageVector? = null
