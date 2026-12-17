package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ForkSpoon: ImageVector
    get() {
        if (_ForkSpoon != null) {
            return _ForkSpoon!!
        }
        _ForkSpoon = ImageVector.Builder(
            name = "ForkSpoon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243f, 880f)
                lineTo(243f, 507f)
                quadTo(186f, 492f, 153f, 451.5f)
                quadTo(120f, 411f, 120f, 357f)
                lineTo(120f, 80f)
                lineTo(180f, 80f)
                lineTo(180f, 327f)
                lineTo(243f, 327f)
                lineTo(243f, 80f)
                lineTo(303f, 80f)
                lineTo(303f, 327f)
                lineTo(367f, 327f)
                lineTo(367f, 80f)
                lineTo(427f, 80f)
                lineTo(427f, 357f)
                quadTo(427f, 412f, 394f, 452f)
                quadTo(361f, 492f, 303f, 507f)
                lineTo(303f, 880f)
                lineTo(243f, 880f)
                close()
                moveTo(656f, 880f)
                lineTo(656f, 491f)
                quadTo(599f, 472f, 565.5f, 417.5f)
                quadTo(532f, 363f, 532f, 288f)
                quadTo(532f, 201f, 577f, 140.5f)
                quadTo(622f, 80f, 686f, 80f)
                quadTo(750f, 80f, 795f, 140.5f)
                quadTo(840f, 201f, 840f, 288f)
                quadTo(840f, 363f, 806.5f, 417.5f)
                quadTo(773f, 472f, 716f, 492f)
                lineTo(716f, 880f)
                lineTo(656f, 880f)
                close()
            }
        }.build()
        return _ForkSpoon!!
    }

@Suppress("ObjectPropertyName")
private var _ForkSpoon: ImageVector? = null
