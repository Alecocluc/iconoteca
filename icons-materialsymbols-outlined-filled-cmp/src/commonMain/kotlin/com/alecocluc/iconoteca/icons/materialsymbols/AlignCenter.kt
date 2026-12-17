package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignCenter: ImageVector
    get() {
        if (_AlignCenter != null) {
            return _AlignCenter!!
        }
        _AlignCenter = ImageVector.Builder(
            name = "AlignCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(80f, 510f)
                close()
                moveTo(290f, 390f)
                lineTo(290f, 290f)
                lineTo(670f, 290f)
                lineTo(670f, 390f)
                lineTo(290f, 390f)
                close()
                moveTo(290f, 670f)
                lineTo(290f, 570f)
                lineTo(670f, 570f)
                lineTo(670f, 670f)
                lineTo(290f, 670f)
                close()
            }
        }.build()
        return _AlignCenter!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenter: ImageVector? = null
