package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Crop: ImageVector
    get() {
        if (_Crop != null) {
            return _Crop!!
        }
        _Crop = ImageVector.Builder(
            name = "Crop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(695f, 920f)
                lineTo(695f, 755f)
                lineTo(265f, 755f)
                quadTo(241f, 755f, 223f, 737f)
                quadTo(205f, 719f, 205f, 695f)
                lineTo(205f, 265f)
                lineTo(40f, 265f)
                lineTo(40f, 205f)
                lineTo(205f, 205f)
                lineTo(205f, 40f)
                lineTo(265f, 40f)
                lineTo(265f, 695f)
                lineTo(920f, 695f)
                lineTo(920f, 755f)
                lineTo(755f, 755f)
                lineTo(755f, 920f)
                lineTo(695f, 920f)
                close()
                moveTo(695f, 635f)
                lineTo(695f, 265f)
                lineTo(325f, 265f)
                lineTo(325f, 205f)
                lineTo(695f, 205f)
                quadTo(719f, 205f, 737f, 223f)
                quadTo(755f, 241f, 755f, 265f)
                lineTo(755f, 635f)
                lineTo(695f, 635f)
                close()
            }
        }.build()
        return _Crop!!
    }

@Suppress("ObjectPropertyName")
private var _Crop: ImageVector? = null
