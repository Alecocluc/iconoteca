package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Crop: ImageVector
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
                moveTo(695f, 890f)
                lineTo(695f, 755f)
                lineTo(265f, 755f)
                quadTo(241f, 755f, 223f, 737f)
                quadTo(205f, 719f, 205f, 695f)
                lineTo(205f, 265f)
                lineTo(70f, 265f)
                quadTo(57.25f, 265f, 48.63f, 256.32f)
                quadTo(40f, 247.65f, 40f, 234.82f)
                quadTo(40f, 222f, 48.63f, 213.5f)
                quadTo(57.25f, 205f, 70f, 205f)
                lineTo(205f, 205f)
                lineTo(205f, 70f)
                quadTo(205f, 57.25f, 213.68f, 48.62f)
                quadTo(222.35f, 40f, 235.18f, 40f)
                quadTo(248f, 40f, 256.5f, 48.62f)
                quadTo(265f, 57.25f, 265f, 70f)
                lineTo(265f, 695f)
                lineTo(890f, 695f)
                quadTo(902.75f, 695f, 911.38f, 703.68f)
                quadTo(920f, 712.35f, 920f, 725.18f)
                quadTo(920f, 738f, 911.38f, 746.5f)
                quadTo(902.75f, 755f, 890f, 755f)
                lineTo(755f, 755f)
                lineTo(755f, 890f)
                quadTo(755f, 902.75f, 746.32f, 911.37f)
                quadTo(737.65f, 920f, 724.82f, 920f)
                quadTo(712f, 920f, 703.5f, 911.37f)
                quadTo(695f, 902.75f, 695f, 890f)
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
