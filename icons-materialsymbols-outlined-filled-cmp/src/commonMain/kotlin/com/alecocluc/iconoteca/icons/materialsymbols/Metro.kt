package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Metro: ImageVector
    get() {
        if (_Metro != null) {
            return _Metro!!
        }
        _Metro = ImageVector.Builder(
            name = "Metro",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(267f, 120f)
                lineTo(480f, 677f)
                lineTo(692f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(740f, 840f)
                lineTo(740f, 281f)
                lineTo(525f, 839f)
                lineTo(435f, 839f)
                lineTo(220f, 285f)
                lineTo(220f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _Metro!!
    }

@Suppress("ObjectPropertyName")
private var _Metro: ImageVector? = null
