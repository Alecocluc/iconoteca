package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Stat1: ImageVector
    get() {
        if (_Stat1 != null) {
            return _Stat1!!
        }
        _Stat1 = ImageVector.Builder(
            name = "Stat1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(282f, 607f)
                lineTo(240f, 565f)
                lineTo(480f, 325f)
                lineTo(720f, 565f)
                lineTo(678f, 607f)
                lineTo(480f, 409f)
                lineTo(282f, 607f)
                close()
            }
        }.build()
        return _Stat1!!
    }

@Suppress("ObjectPropertyName")
private var _Stat1: ImageVector? = null
