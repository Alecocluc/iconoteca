package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Earbuds: ImageVector
    get() {
        if (_Earbuds != null) {
            return _Earbuds!!
        }
        _Earbuds = ImageVector.Builder(
            name = "Earbuds",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(177f, 783f)
                quadTo(120f, 726f, 120f, 645f)
                lineTo(120f, 222f)
                quadTo(120f, 180f, 156f, 150f)
                quadTo(192f, 120f, 234f, 120f)
                quadTo(276f, 120f, 312f, 156f)
                quadTo(348f, 192f, 348f, 234f)
                quadTo(348f, 280f, 314f, 314f)
                quadTo(280f, 348f, 234f, 348f)
                lineTo(180f, 348f)
                lineTo(180f, 645f)
                quadTo(180f, 702f, 219f, 741f)
                quadTo(258f, 780f, 315f, 780f)
                quadTo(372f, 780f, 411f, 741f)
                quadTo(450f, 702f, 450f, 645f)
                lineTo(450f, 314f)
                quadTo(450f, 233f, 507f, 176.5f)
                quadTo(564f, 120f, 645f, 120f)
                quadTo(726f, 120f, 783f, 176.5f)
                quadTo(840f, 233f, 840f, 314f)
                lineTo(840f, 725f)
                quadTo(840f, 772f, 812f, 806f)
                quadTo(784f, 840f, 737f, 840f)
                quadTo(691f, 840f, 651.5f, 806f)
                quadTo(612f, 772f, 612f, 725f)
                quadTo(612f, 679f, 645.5f, 645f)
                quadTo(679f, 611f, 725f, 611f)
                lineTo(780f, 611f)
                lineTo(780f, 314f)
                quadTo(780f, 258f, 740.5f, 219f)
                quadTo(701f, 180f, 645f, 180f)
                quadTo(589f, 180f, 549.5f, 219f)
                quadTo(510f, 258f, 510f, 314f)
                lineTo(510f, 645f)
                quadTo(510f, 726f, 453f, 783f)
                quadTo(396f, 840f, 315f, 840f)
                quadTo(234f, 840f, 177f, 783f)
                close()
            }
        }.build()
        return _Earbuds!!
    }

@Suppress("ObjectPropertyName")
private var _Earbuds: ImageVector? = null
