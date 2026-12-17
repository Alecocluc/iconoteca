package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Details: ImageVector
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
                moveTo(80f, 840f)
                lineTo(480f, 120f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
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
