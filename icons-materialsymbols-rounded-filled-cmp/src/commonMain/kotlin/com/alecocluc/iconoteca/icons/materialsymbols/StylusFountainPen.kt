package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.StylusFountainPen: ImageVector
    get() {
        if (_StylusFountainPen != null) {
            return _StylusFountainPen!!
        }
        _StylusFountainPen = ImageVector.Builder(
            name = "StylusFountainPen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(331f, 634f)
                lineTo(629f, 634f)
                quadTo(640f, 634f, 648.5f, 627.5f)
                quadTo(657f, 621f, 659f, 611f)
                lineTo(736f, 294f)
                quadTo(738f, 286f, 735.5f, 278f)
                quadTo(733f, 270f, 727f, 265f)
                lineTo(535f, 90f)
                quadTo(527f, 83f, 518.5f, 87f)
                quadTo(510f, 91f, 510f, 101f)
                lineTo(510f, 292f)
                quadTo(524f, 300f, 533f, 314f)
                quadTo(542f, 328f, 542f, 345f)
                quadTo(542f, 370f, 524f, 388f)
                quadTo(506f, 406f, 480f, 406f)
                quadTo(454f, 406f, 436f, 388f)
                quadTo(418f, 370f, 418f, 345f)
                quadTo(418f, 328f, 427f, 314f)
                quadTo(436f, 300f, 450f, 292f)
                lineTo(450f, 101f)
                quadTo(450f, 91f, 441.5f, 87f)
                quadTo(433f, 83f, 425f, 90f)
                lineTo(233f, 265f)
                quadTo(227f, 270f, 224.5f, 278f)
                quadTo(222f, 286f, 224f, 294f)
                lineTo(301f, 611f)
                quadTo(303f, 621f, 311.5f, 627.5f)
                quadTo(320f, 634f, 331f, 634f)
                close()
                moveTo(203f, 840f)
                quadTo(187f, 840f, 178.5f, 827.5f)
                quadTo(170f, 815f, 175f, 800f)
                lineTo(181f, 783f)
                quadTo(189f, 761f, 208f, 747.5f)
                quadTo(227f, 734f, 250f, 734f)
                lineTo(710f, 734f)
                quadTo(733f, 734f, 752f, 747.5f)
                quadTo(771f, 761f, 779f, 783f)
                lineTo(785f, 800f)
                quadTo(790f, 815f, 781.5f, 827.5f)
                quadTo(773f, 840f, 757f, 840f)
                lineTo(203f, 840f)
                close()
            }
        }.build()
        return _StylusFountainPen!!
    }

@Suppress("ObjectPropertyName")
private var _StylusFountainPen: ImageVector? = null
