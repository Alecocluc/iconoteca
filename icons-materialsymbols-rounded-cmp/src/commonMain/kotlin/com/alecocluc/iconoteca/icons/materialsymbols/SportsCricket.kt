package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SportsCricket: ImageVector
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
                moveTo(579f, 570f)
                lineTo(479f, 670f)
                quadTo(469f, 680f, 453.5f, 680f)
                quadTo(438f, 680f, 428f, 670f)
                lineTo(90f, 332f)
                quadTo(80f, 322f, 80f, 309f)
                quadTo(80f, 296f, 90f, 286f)
                lineTo(190f, 186f)
                quadTo(200f, 176f, 215.5f, 173f)
                quadTo(231f, 170f, 241f, 180f)
                lineTo(579f, 518f)
                quadTo(589f, 528f, 589f, 544f)
                quadTo(589f, 560f, 579f, 570f)
                close()
                moveTo(454f, 611f)
                lineTo(520f, 545f)
                lineTo(218f, 243f)
                lineTo(152f, 309f)
                lineTo(454f, 611f)
                close()
                moveTo(727f, 854f)
                lineTo(573f, 700f)
                lineTo(617f, 656f)
                lineTo(771f, 810f)
                quadTo(780f, 819f, 780f, 832f)
                quadTo(780f, 845f, 771f, 854f)
                quadTo(762f, 863f, 749f, 863f)
                quadTo(736f, 863f, 727f, 854f)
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
                moveTo(800.5f, 259.5f)
                quadTo(821f, 239f, 821f, 210f)
                quadTo(821f, 181f, 800.5f, 160.5f)
                quadTo(780f, 140f, 751f, 140f)
                quadTo(722f, 140f, 701.5f, 160.5f)
                quadTo(681f, 181f, 681f, 210f)
                quadTo(681f, 239f, 701.5f, 259.5f)
                quadTo(722f, 280f, 751f, 280f)
                quadTo(780f, 280f, 800.5f, 259.5f)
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
