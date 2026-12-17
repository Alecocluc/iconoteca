package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Toolbar: ImageVector
    get() {
        if (_Toolbar != null) {
            return _Toolbar!!
        }
        _Toolbar = ImageVector.Builder(
            name = "Toolbar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 327f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 327f)
                lineTo(120f, 327f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 387f)
                lineTo(840f, 387f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _Toolbar!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbar: ImageVector? = null
