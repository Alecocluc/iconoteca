package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ShoppingCart: ImageVector
    get() {
        if (_ShoppingCart != null) {
            return _ShoppingCart!!
        }
        _ShoppingCart = ImageVector.Builder(
            name = "ShoppingCart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 858f)
                quadTo(215f, 837f, 215f, 807f)
                quadTo(215f, 777f, 236f, 756f)
                quadTo(257f, 735f, 287f, 735f)
                quadTo(317f, 735f, 338f, 756f)
                quadTo(359f, 777f, 359f, 807f)
                quadTo(359f, 837f, 338f, 858f)
                quadTo(317f, 879f, 287f, 879f)
                quadTo(257f, 879f, 236f, 858f)
                close()
                moveTo(636f, 858f)
                quadTo(615f, 837f, 615f, 807f)
                quadTo(615f, 777f, 636f, 756f)
                quadTo(657f, 735f, 687f, 735f)
                quadTo(717f, 735f, 738f, 756f)
                quadTo(759f, 777f, 759f, 807f)
                quadTo(759f, 837f, 738f, 858f)
                quadTo(717f, 879f, 687f, 879f)
                quadTo(657f, 879f, 636f, 858f)
                close()
                moveTo(235f, 219f)
                lineTo(345f, 447f)
                lineTo(633f, 447f)
                lineTo(758f, 219f)
                lineTo(235f, 219f)
                close()
                moveTo(205f, 159f)
                lineTo(864f, 159f)
                lineTo(671f, 507f)
                lineTo(324f, 507f)
                lineTo(268f, 611f)
                lineTo(759f, 611f)
                lineTo(759f, 671f)
                lineTo(168f, 671f)
                lineTo(281f, 462f)
                lineTo(129f, 140f)
                lineTo(51f, 140f)
                lineTo(51f, 80f)
                lineTo(168f, 80f)
                lineTo(205f, 159f)
                close()
                moveTo(345f, 447f)
                lineTo(633f, 447f)
                lineTo(345f, 447f)
                close()
            }
        }.build()
        return _ShoppingCart!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCart: ImageVector? = null
