package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VerticalShadesClosed: ImageVector
    get() {
        if (_VerticalShadesClosed != null) {
            return _VerticalShadesClosed!!
        }
        _VerticalShadesClosed = ImageVector.Builder(
            name = "VerticalShadesClosed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(160f, 780f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(305f, 780f)
                lineTo(305f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 780f)
                close()
                moveTo(365f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 180f)
                lineTo(365f, 180f)
                lineTo(365f, 780f)
                close()
                moveTo(510f, 780f)
                lineTo(595f, 780f)
                lineTo(595f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 780f)
                close()
                moveTo(655f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 180f)
                lineTo(655f, 180f)
                lineTo(655f, 780f)
                close()
            }
        }.build()
        return _VerticalShadesClosed!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalShadesClosed: ImageVector? = null
