package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Browse: ImageVector
    get() {
        if (_Browse != null) {
            return _Browse!!
        }
        _Browse = ImageVector.Builder(
            name = "Browse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 595f)
                lineTo(450f, 595f)
                lineTo(450f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(510f, 840f)
                lineTo(510f, 425f)
                lineTo(840f, 425f)
                lineTo(840f, 840f)
                lineTo(510f, 840f)
                close()
                moveTo(120f, 535f)
                lineTo(120f, 120f)
                lineTo(450f, 120f)
                lineTo(450f, 535f)
                lineTo(120f, 535f)
                close()
                moveTo(510f, 365f)
                lineTo(510f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 365f)
                lineTo(510f, 365f)
                close()
            }
        }.build()
        return _Browse!!
    }

@Suppress("ObjectPropertyName")
private var _Browse: ImageVector? = null
