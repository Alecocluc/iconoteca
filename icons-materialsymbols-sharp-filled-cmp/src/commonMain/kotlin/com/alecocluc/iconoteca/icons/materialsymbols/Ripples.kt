package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Ripples: ImageVector
    get() {
        if (_Ripples != null) {
            return _Ripples!!
        }
        _Ripples = ImageVector.Builder(
            name = "Ripples",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(549f, 180f)
                quadTo(536f, 201f, 530f, 224.48f)
                quadTo(524f, 247.95f, 524f, 272f)
                quadTo(524f, 338.83f, 571.59f, 386.41f)
                quadTo(619.17f, 434f, 686f, 434f)
                quadTo(710.73f, 434f, 734.86f, 428f)
                quadTo(759f, 422f, 780f, 409f)
                lineTo(780f, 180f)
                lineTo(549f, 180f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _Ripples!!
    }

@Suppress("ObjectPropertyName")
private var _Ripples: ImageVector? = null
