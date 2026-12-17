package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Details: ImageVector
    get() {
        if (_Details != null) {
            return _Details!!
        }
        _Details = ImageVector.Builder(
            name = "Details",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(131f, 840f)
                quadTo(114f, 840f, 105.5f, 825f)
                quadTo(97f, 810f, 105f, 795f)
                lineTo(454f, 167f)
                quadTo(462f, 151f, 480f, 151f)
                quadTo(498f, 151f, 506f, 167f)
                lineTo(855f, 795f)
                quadTo(863f, 810f, 854.5f, 825f)
                quadTo(846f, 840f, 829f, 840f)
                lineTo(131f, 840f)
                close()
                moveTo(182f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 298f)
                lineTo(182f, 780f)
                close()
                moveTo(510f, 780f)
                lineTo(778f, 780f)
                lineTo(510f, 298f)
                lineTo(510f, 780f)
                close()
            }
        }.build()
        return _Details!!
    }

@Suppress("ObjectPropertyName")
private var _Details: ImageVector? = null
