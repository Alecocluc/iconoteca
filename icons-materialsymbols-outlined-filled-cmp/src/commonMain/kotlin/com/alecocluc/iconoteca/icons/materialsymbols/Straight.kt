package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Straight: ImageVector
    get() {
        if (_Straight != null) {
            return _Straight!!
        }
        _Straight = ImageVector.Builder(
            name = "Straight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 840f)
                lineTo(450f, 234f)
                lineTo(360f, 324f)
                lineTo(318f, 282f)
                lineTo(480f, 120f)
                lineTo(642f, 282f)
                lineTo(600f, 324f)
                lineTo(510f, 234f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
            }
        }.build()
        return _Straight!!
    }

@Suppress("ObjectPropertyName")
private var _Straight: ImageVector? = null
