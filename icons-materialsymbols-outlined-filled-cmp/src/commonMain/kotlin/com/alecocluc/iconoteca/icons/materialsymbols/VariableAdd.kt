package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VariableAdd: ImageVector
    get() {
        if (_VariableAdd != null) {
            return _VariableAdd!!
        }
        _VariableAdd = ImageVector.Builder(
            name = "VariableAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 680f)
                lineTo(120f, 280f)
                lineTo(840f, 280f)
                lineTo(840f, 442f)
                quadTo(832f, 441f, 825.03f, 440.5f)
                quadTo(818.07f, 440f, 810f, 440f)
                quadTo(722.5f, 440f, 661.25f, 501.25f)
                quadTo(600f, 562.5f, 600f, 650f)
                quadTo(600f, 658.07f, 600.5f, 665.03f)
                quadTo(601f, 672f, 602f, 680f)
                lineTo(120f, 680f)
                close()
                moveTo(780f, 800f)
                lineTo(780f, 680f)
                lineTo(660f, 680f)
                lineTo(660f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 500f)
                lineTo(840f, 500f)
                lineTo(840f, 620f)
                lineTo(960f, 620f)
                lineTo(960f, 680f)
                lineTo(840f, 680f)
                lineTo(840f, 800f)
                lineTo(780f, 800f)
                close()
            }
        }.build()
        return _VariableAdd!!
    }

@Suppress("ObjectPropertyName")
private var _VariableAdd: ImageVector? = null
