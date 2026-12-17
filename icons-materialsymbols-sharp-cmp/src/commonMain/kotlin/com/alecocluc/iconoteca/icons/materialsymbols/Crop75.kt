package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Crop75: ImageVector
    get() {
        if (_Crop75 != null) {
            return _Crop75!!
        }
        _Crop75 = ImageVector.Builder(
            name = "Crop75",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 760f)
                lineTo(120f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 760f)
                lineTo(120f, 760f)
                close()
                moveTo(180f, 700f)
                lineTo(780f, 700f)
                lineTo(780f, 260f)
                lineTo(180f, 260f)
                lineTo(180f, 700f)
                close()
                moveTo(180f, 700f)
                lineTo(180f, 260f)
                lineTo(180f, 700f)
                close()
            }
        }.build()
        return _Crop75!!
    }

@Suppress("ObjectPropertyName")
private var _Crop75: ImageVector? = null
