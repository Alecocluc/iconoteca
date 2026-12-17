package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Padding: ImageVector
    get() {
        if (_Padding != null) {
            return _Padding!!
        }
        _Padding = ImageVector.Builder(
            name = "Padding",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(277f, 332f)
                lineTo(337f, 332f)
                lineTo(337f, 272f)
                lineTo(277f, 272f)
                lineTo(277f, 332f)
                close()
                moveTo(450f, 332f)
                lineTo(510f, 332f)
                lineTo(510f, 272f)
                lineTo(450f, 272f)
                lineTo(450f, 332f)
                close()
                moveTo(623f, 332f)
                lineTo(683f, 332f)
                lineTo(683f, 272f)
                lineTo(623f, 272f)
                lineTo(623f, 332f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Padding!!
    }

@Suppress("ObjectPropertyName")
private var _Padding: ImageVector? = null
