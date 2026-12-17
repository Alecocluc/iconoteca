package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BreakfastDining: ImageVector
    get() {
        if (_BreakfastDining != null) {
            return _BreakfastDining!!
        }
        _BreakfastDining = ImageVector.Builder(
            name = "BreakfastDining",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170f, 840f)
                lineTo(170f, 413f)
                quadTo(131f, 391f, 105.5f, 356.5f)
                quadTo(80f, 322f, 80f, 268f)
                quadTo(80f, 205f, 122.5f, 162.5f)
                quadTo(165f, 120f, 228f, 120f)
                lineTo(732f, 120f)
                quadTo(795f, 120f, 837.5f, 162.5f)
                quadTo(880f, 205f, 880f, 268f)
                quadTo(880f, 322f, 854.5f, 356.5f)
                quadTo(829f, 391f, 791f, 413f)
                lineTo(791f, 840f)
                lineTo(170f, 840f)
                close()
                moveTo(481f, 732f)
                lineTo(694f, 519f)
                lineTo(481f, 306f)
                lineTo(268f, 519f)
                lineTo(481f, 732f)
                close()
                moveTo(480f, 650f)
                lineTo(352f, 522f)
                lineTo(480f, 394f)
                lineTo(608f, 522f)
                lineTo(480f, 650f)
                close()
            }
        }.build()
        return _BreakfastDining!!
    }

@Suppress("ObjectPropertyName")
private var _BreakfastDining: ImageVector? = null
