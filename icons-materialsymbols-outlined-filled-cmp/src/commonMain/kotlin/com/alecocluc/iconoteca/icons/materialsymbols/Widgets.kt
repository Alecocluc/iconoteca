package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Widgets: ImageVector
    get() {
        if (_Widgets != null) {
            return _Widgets!!
        }
        _Widgets = ImageVector.Builder(
            name = "Widgets",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(679f, 494f)
                lineTo(466f, 281f)
                lineTo(679f, 68f)
                lineTo(892f, 281f)
                lineTo(679f, 494f)
                close()
                moveTo(120f, 422f)
                lineTo(120f, 121f)
                lineTo(421f, 121f)
                lineTo(421f, 422f)
                lineTo(120f, 422f)
                close()
                moveTo(538f, 840f)
                lineTo(538f, 539f)
                lineTo(839f, 539f)
                lineTo(839f, 840f)
                lineTo(538f, 840f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 539f)
                lineTo(421f, 539f)
                lineTo(421f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _Widgets!!
    }

@Suppress("ObjectPropertyName")
private var _Widgets: ImageVector? = null
