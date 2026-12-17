package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Ripples: ImageVector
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
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 409f)
                quadTo(759f, 422f, 734.86f, 428f)
                quadTo(710.73f, 434f, 686f, 434f)
                quadTo(619.17f, 434f, 571.59f, 386.41f)
                quadTo(524f, 338.83f, 524f, 272f)
                quadTo(524f, 247.95f, 530f, 224.48f)
                quadTo(536f, 201f, 549f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _Ripples!!
    }

@Suppress("ObjectPropertyName")
private var _Ripples: ImageVector? = null
