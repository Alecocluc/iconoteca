package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StylusFountainPen: ImageVector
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
                lineTo(653f, 634f)
                lineTo(740f, 277f)
                lineTo(510f, 67f)
                lineTo(510f, 292f)
                quadTo(524f, 300f, 533f, 314.06f)
                quadTo(542f, 328.12f, 542f, 345f)
                quadTo(542f, 370.27f, 523.78f, 388.14f)
                quadTo(505.56f, 406f, 479.78f, 406f)
                quadTo(454f, 406f, 436f, 388.14f)
                quadTo(418f, 370.27f, 418f, 345f)
                quadTo(418f, 328.12f, 427f, 314.06f)
                quadTo(436f, 300f, 450f, 292f)
                lineTo(450f, 67f)
                lineTo(220f, 277f)
                lineTo(307f, 634f)
                close()
                moveTo(160f, 840f)
                lineTo(181.27f, 782.94f)
                quadTo(189f, 761f, 207.84f, 747.5f)
                quadTo(226.68f, 734f, 250f, 734f)
                lineTo(710f, 734f)
                quadTo(733.32f, 734f, 752.16f, 747.5f)
                quadTo(771f, 761f, 778.73f, 782.94f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
            }
        }.build()
        return _StylusFountainPen!!
    }

@Suppress("ObjectPropertyName")
private var _StylusFountainPen: ImageVector? = null
