package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Tornado: ImageVector
    get() {
        if (_Tornado != null) {
            return _Tornado!!
        }
        _Tornado = ImageVector.Builder(
            name = "Tornado",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 120f)
                lineTo(920f, 120f)
                lineTo(798f, 330f)
                lineTo(162f, 330f)
                lineTo(40f, 120f)
                close()
                moveTo(196f, 390f)
                lineTo(764f, 390f)
                lineTo(683f, 530f)
                lineTo(277f, 530f)
                lineTo(196f, 390f)
                close()
                moveTo(312f, 590f)
                lineTo(647f, 590f)
                lineTo(480f, 880f)
                lineTo(312f, 590f)
                close()
            }
        }.build()
        return _Tornado!!
    }

@Suppress("ObjectPropertyName")
private var _Tornado: ImageVector? = null
