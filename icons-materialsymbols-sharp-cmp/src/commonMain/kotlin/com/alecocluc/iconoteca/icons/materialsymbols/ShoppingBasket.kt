package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ShoppingBasket: ImageVector
    get() {
        if (_ShoppingBasket != null) {
            return _ShoppingBasket!!
        }
        _ShoppingBasket = ImageVector.Builder(
            name = "ShoppingBasket",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(27f, 360f)
                lineTo(269f, 360f)
                lineTo(479f, 53f)
                lineTo(688f, 360f)
                lineTo(934f, 360f)
                lineTo(799f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(206f, 780f)
                lineTo(754f, 780f)
                lineTo(855f, 420f)
                lineTo(106f, 420f)
                lineTo(206f, 780f)
                close()
                moveTo(522.5f, 642.5f)
                quadTo(540f, 625f, 540f, 600f)
                quadTo(540f, 575f, 522.5f, 557.5f)
                quadTo(505f, 540f, 480f, 540f)
                quadTo(455f, 540f, 437.5f, 557.5f)
                quadTo(420f, 575f, 420f, 600f)
                quadTo(420f, 625f, 437.5f, 642.5f)
                quadTo(455f, 660f, 480f, 660f)
                quadTo(505f, 660f, 522.5f, 642.5f)
                close()
                moveTo(342f, 360f)
                lineTo(615f, 360f)
                lineTo(479f, 160f)
                lineTo(342f, 360f)
                close()
                moveTo(481f, 600f)
                close()
            }
        }.build()
        return _ShoppingBasket!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBasket: ImageVector? = null
