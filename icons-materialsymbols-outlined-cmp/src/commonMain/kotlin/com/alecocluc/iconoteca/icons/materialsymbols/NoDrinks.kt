package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NoDrinks: ImageVector
    get() {
        if (_NoDrinks != null) {
            return _NoDrinks!!
        }
        _NoDrinks = ImageVector.Builder(
            name = "NoDrinks",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 840f)
                lineTo(240f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 536f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                lineTo(510f, 596f)
                lineTo(510f, 780f)
                lineTo(720f, 780f)
                lineTo(720f, 840f)
                lineTo(240f, 840f)
                close()
                moveTo(564f, 478f)
                lineTo(522f, 436f)
                lineTo(624f, 325f)
                lineTo(411f, 325f)
                lineTo(351f, 265f)
                lineTo(679f, 265f)
                lineTo(762f, 184f)
                lineTo(270f, 184f)
                lineTo(206f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(564f, 478f)
                close()
                moveTo(466f, 380f)
                close()
            }
        }.build()
        return _NoDrinks!!
    }

@Suppress("ObjectPropertyName")
private var _NoDrinks: ImageVector? = null
