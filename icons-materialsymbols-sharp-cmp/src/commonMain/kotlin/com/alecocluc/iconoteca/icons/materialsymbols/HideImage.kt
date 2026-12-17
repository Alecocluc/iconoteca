package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HideImage: ImageVector
    get() {
        if (_HideImage != null) {
            return _HideImage!!
        }
        _HideImage = ImageVector.Builder(
            name = "HideImage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 727f)
                lineTo(780f, 667f)
                lineTo(780f, 180f)
                lineTo(293f, 180f)
                lineTo(233f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 727f)
                close()
                moveTo(806f, 904f)
                lineTo(742f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 218f)
                lineTo(57f, 155f)
                lineTo(100f, 112f)
                lineTo(849f, 861f)
                lineTo(806f, 904f)
                close()
                moveTo(236f, 683f)
                lineTo(353f, 531f)
                lineTo(446f, 658f)
                lineTo(496f, 593f)
                lineTo(180f, 277f)
                lineTo(180f, 780f)
                lineTo(683f, 780f)
                lineTo(586f, 683f)
                lineTo(236f, 683f)
                close()
                moveTo(537f, 423f)
                close()
                moveTo(432f, 528f)
                close()
            }
        }.build()
        return _HideImage!!
    }

@Suppress("ObjectPropertyName")
private var _HideImage: ImageVector? = null
