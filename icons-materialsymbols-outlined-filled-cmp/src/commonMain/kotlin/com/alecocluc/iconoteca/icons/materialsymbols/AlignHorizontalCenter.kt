package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignHorizontalCenter: ImageVector
    get() {
        if (_AlignHorizontalCenter != null) {
            return _AlignHorizontalCenter!!
        }
        _AlignHorizontalCenter = ImageVector.Builder(
            name = "AlignHorizontalCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 880f)
                lineTo(450f, 670f)
                lineTo(240f, 670f)
                lineTo(240f, 570f)
                lineTo(450f, 570f)
                lineTo(450f, 390f)
                lineTo(120f, 390f)
                lineTo(120f, 290f)
                lineTo(450f, 290f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 290f)
                lineTo(840f, 290f)
                lineTo(840f, 390f)
                lineTo(510f, 390f)
                lineTo(510f, 570f)
                lineTo(720f, 570f)
                lineTo(720f, 670f)
                lineTo(510f, 670f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
            }
        }.build()
        return _AlignHorizontalCenter!!
    }

@Suppress("ObjectPropertyName")
private var _AlignHorizontalCenter: ImageVector? = null
