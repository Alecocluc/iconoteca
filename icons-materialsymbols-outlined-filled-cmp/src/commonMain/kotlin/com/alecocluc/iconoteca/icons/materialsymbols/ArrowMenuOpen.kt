package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowMenuOpen: ImageVector
    get() {
        if (_ArrowMenuOpen != null) {
            return _ArrowMenuOpen!!
        }
        _ArrowMenuOpen = ImageVector.Builder(
            name = "ArrowMenuOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 840f)
                lineTo(360f, 120f)
                lineTo(420f, 120f)
                lineTo(420f, 840f)
                lineTo(360f, 840f)
                close()
                moveTo(535f, 659f)
                lineTo(535f, 301f)
                lineTo(720f, 480f)
                lineTo(535f, 659f)
                close()
            }
        }.build()
        return _ArrowMenuOpen!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMenuOpen: ImageVector? = null
