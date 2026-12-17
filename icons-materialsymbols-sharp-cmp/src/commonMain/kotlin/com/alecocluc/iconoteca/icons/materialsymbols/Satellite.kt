package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Satellite: ImageVector
    get() {
        if (_Satellite != null) {
            return _Satellite!!
        }
        _Satellite = ImageVector.Builder(
            name = "Satellite",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234f, 680f)
                lineTo(724f, 680f)
                lineTo(577f, 484f)
                lineTo(445f, 655f)
                lineTo(352f, 528f)
                lineTo(234f, 680f)
                close()
                moveTo(240f, 462f)
                quadTo(333f, 462f, 397.5f, 397.25f)
                quadTo(462f, 332.5f, 462f, 240f)
                lineTo(408f, 240f)
                quadTo(408f, 310f, 359.16f, 359f)
                quadTo(310.33f, 408f, 240f, 408f)
                lineTo(240f, 462f)
                close()
                moveTo(240f, 331f)
                quadTo(279f, 331f, 307f, 304.31f)
                quadTo(335f, 277.62f, 335f, 240f)
                lineTo(240f, 240f)
                lineTo(240f, 331f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Satellite!!
    }

@Suppress("ObjectPropertyName")
private var _Satellite: ImageVector? = null
