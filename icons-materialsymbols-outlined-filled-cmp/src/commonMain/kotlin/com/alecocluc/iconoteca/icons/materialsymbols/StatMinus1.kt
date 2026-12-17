package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StatMinus1: ImageVector
    get() {
        if (_StatMinus1 != null) {
            return _StatMinus1!!
        }
        _StatMinus1 = ImageVector.Builder(
            name = "StatMinus1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 603f)
                lineTo(240f, 363f)
                lineTo(282f, 321f)
                lineTo(480f, 519f)
                lineTo(678f, 321f)
                lineTo(720f, 363f)
                lineTo(480f, 603f)
                close()
            }
        }.build()
        return _StatMinus1!!
    }

@Suppress("ObjectPropertyName")
private var _StatMinus1: ImageVector? = null
