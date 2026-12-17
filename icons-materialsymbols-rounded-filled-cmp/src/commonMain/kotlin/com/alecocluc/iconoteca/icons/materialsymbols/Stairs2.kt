package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Stairs2: ImageVector
    get() {
        if (_Stairs2 != null) {
            return _Stairs2!!
        }
        _Stairs2 = ImageVector.Builder(
            name = "Stairs2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 760f)
                quadTo(97.25f, 760f, 88.63f, 751.32f)
                quadTo(80f, 742.65f, 80f, 729.82f)
                quadTo(80f, 717f, 88.63f, 708.5f)
                quadTo(97.25f, 700f, 110f, 700f)
                lineTo(327f, 700f)
                lineTo(327f, 480f)
                quadTo(327f, 467.25f, 335.63f, 458.62f)
                quadTo(344.25f, 450f, 357f, 450f)
                lineTo(573f, 450f)
                lineTo(573f, 230f)
                quadTo(573f, 217.25f, 581.63f, 208.62f)
                quadTo(590.25f, 200f, 603f, 200f)
                lineTo(850f, 200f)
                quadTo(862.75f, 200f, 871.38f, 208.68f)
                quadTo(880f, 217.35f, 880f, 230.18f)
                quadTo(880f, 243f, 871.38f, 251.5f)
                quadTo(862.75f, 260f, 850f, 260f)
                lineTo(633f, 260f)
                lineTo(633f, 480f)
                quadTo(633f, 492.75f, 624.38f, 501.37f)
                quadTo(615.75f, 510f, 603f, 510f)
                lineTo(387f, 510f)
                lineTo(387f, 730f)
                quadTo(387f, 742.75f, 378.38f, 751.37f)
                quadTo(369.75f, 760f, 357f, 760f)
                lineTo(110f, 760f)
                close()
            }
        }.build()
        return _Stairs2!!
    }

@Suppress("ObjectPropertyName")
private var _Stairs2: ImageVector? = null
