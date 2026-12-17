package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Sliders: ImageVector
    get() {
        if (_Sliders != null) {
            return _Sliders!!
        }
        _Sliders = ImageVector.Builder(
            name = "Sliders",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(81f, 600f)
                lineTo(81f, 360f)
                lineTo(879f, 360f)
                lineTo(879f, 600f)
                lineTo(81f, 600f)
                close()
                moveTo(566f, 540f)
                lineTo(823f, 540f)
                lineTo(823f, 420f)
                lineTo(566f, 420f)
                lineTo(566f, 540f)
                close()
            }
        }.build()
        return _Sliders!!
    }

@Suppress("ObjectPropertyName")
private var _Sliders: ImageVector? = null
