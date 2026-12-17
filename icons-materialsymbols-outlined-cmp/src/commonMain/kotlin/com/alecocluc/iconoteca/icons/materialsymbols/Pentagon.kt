package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Pentagon: ImageVector
    get() {
        if (_Pentagon != null) {
            return _Pentagon!!
        }
        _Pentagon = ImageVector.Builder(
            name = "Pentagon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(283.6f, 780f)
                lineTo(676f, 780f)
                lineTo(809f, 383f)
                lineTo(480f, 154f)
                lineTo(151f, 383f)
                lineTo(283.6f, 780f)
                close()
                moveTo(240f, 840f)
                lineTo(80f, 360f)
                lineTo(480f, 80f)
                lineTo(880f, 360f)
                lineTo(720f, 840f)
                lineTo(240f, 840f)
                close()
                moveTo(480f, 467f)
                close()
            }
        }.build()
        return _Pentagon!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagon: ImageVector? = null
