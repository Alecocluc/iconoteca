package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Crop916: ImageVector
    get() {
        if (_Crop916 != null) {
            return _Crop916!!
        }
        _Crop916 = ImageVector.Builder(
            name = "Crop916",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(275f, 840f)
                lineTo(275f, 120f)
                lineTo(685f, 120f)
                lineTo(685f, 840f)
                lineTo(275f, 840f)
                close()
                moveTo(335f, 180f)
                lineTo(335f, 780f)
                lineTo(625f, 780f)
                lineTo(625f, 180f)
                lineTo(335f, 180f)
                close()
                moveTo(335f, 780f)
                lineTo(335f, 180f)
                lineTo(335f, 780f)
                close()
            }
        }.build()
        return _Crop916!!
    }

@Suppress("ObjectPropertyName")
private var _Crop916: ImageVector? = null
