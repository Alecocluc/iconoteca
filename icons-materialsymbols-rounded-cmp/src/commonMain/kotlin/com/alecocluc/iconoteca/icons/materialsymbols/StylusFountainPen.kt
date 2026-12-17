package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.StylusFountainPen: ImageVector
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
                quadTo(320.23f, 634f, 311.77f, 627.69f)
                quadTo(303.31f, 621.39f, 301f, 611f)
                lineTo(224f, 294f)
                quadTo(222f, 286f, 224.5f, 278f)
                quadTo(227f, 270f, 233f, 265f)
                lineTo(460f, 58f)
                quadTo(468.19f, 50f, 480.09f, 50f)
                quadTo(492f, 50f, 500f, 58f)
                lineTo(727f, 265f)
                quadTo(733f, 270f, 735.5f, 278f)
                quadTo(738f, 286f, 736f, 294f)
                lineTo(659f, 611f)
                quadTo(656.69f, 621.39f, 648.23f, 627.69f)
                quadTo(639.77f, 634f, 629f, 634f)
                lineTo(331f, 634f)
                close()
                moveTo(354f, 574f)
                lineTo(606f, 574f)
                lineTo(674f, 297f)
                lineTo(510f, 149f)
                lineTo(510f, 292f)
                quadTo(524f, 300f, 533f, 314.06f)
                quadTo(542f, 328.12f, 542f, 345f)
                quadTo(542f, 370.27f, 523.78f, 388.14f)
                quadTo(505.56f, 406f, 479.78f, 406f)
                quadTo(454f, 406f, 436f, 388.14f)
                quadTo(418f, 370.27f, 418f, 345f)
                quadTo(418f, 328.12f, 427f, 314.06f)
                quadTo(436f, 300f, 450f, 292f)
                lineTo(450f, 149f)
                lineTo(286f, 297f)
                lineTo(354f, 574f)
                close()
                moveTo(203f, 840f)
                quadTo(187f, 840f, 178.5f, 827.5f)
                quadTo(170f, 815f, 175f, 800f)
                lineTo(181f, 783f)
                quadTo(189f, 761f, 207.84f, 747.5f)
                quadTo(226.68f, 734f, 250f, 734f)
                lineTo(710f, 734f)
                quadTo(733.32f, 734f, 752.16f, 747.5f)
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
