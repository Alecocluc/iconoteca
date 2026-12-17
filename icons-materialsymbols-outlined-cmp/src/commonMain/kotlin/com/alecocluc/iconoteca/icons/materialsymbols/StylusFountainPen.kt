package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.StylusFountainPen: ImageVector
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
                moveTo(307f, 634f)
                lineTo(220f, 277f)
                lineTo(480f, 40f)
                lineTo(740f, 277f)
                lineTo(653f, 634f)
                lineTo(307f, 634f)
                close()
                moveTo(354f, 574f)
                lineTo(606f, 574f)
                lineTo(674f, 297f)
                lineTo(510f, 149f)
                lineTo(510f, 292f)
                quadTo(524f, 300f, 533f, 314f)
                quadTo(542f, 328f, 542f, 345f)
                quadTo(542f, 370f, 524f, 388f)
                quadTo(506f, 406f, 480f, 406f)
                quadTo(454f, 406f, 436f, 388f)
                quadTo(418f, 370f, 418f, 345f)
                quadTo(418f, 328f, 427f, 314f)
                quadTo(436f, 300f, 450f, 292f)
                lineTo(450f, 149f)
                lineTo(286f, 297f)
                lineTo(354f, 574f)
                close()
                moveTo(160f, 840f)
                lineTo(181f, 783f)
                quadTo(189f, 761f, 208f, 747.5f)
                quadTo(227f, 734f, 250f, 734f)
                lineTo(710f, 734f)
                quadTo(733f, 734f, 752f, 747.5f)
                quadTo(771f, 761f, 779f, 783f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
            }
        }.build()
        return _StylusFountainPen!!
    }

@Suppress("ObjectPropertyName")
private var _StylusFountainPen: ImageVector? = null
