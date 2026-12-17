package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ShoppingBasket: ImageVector
    get() {
        if (_ShoppingBasket != null) {
            return _ShoppingBasket!!
        }
        _ShoppingBasket = ImageVector.Builder(
            name = "ShoppingBasket",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.21f, 9f)
                lineToRelative(-4.39f, -6.57f)
                arcToRelative(1f, 1f, 0f, false, false, -1.66f, 0f)
                lineTo(6.77f, 9f)
                horizontalLineTo(0.69f)
                lineTo(4f, 21f)
                horizontalLineToRelative(16.02f)
                lineToRelative(3.29f, -12f)
                horizontalLineToRelative(-6.1f)
                close()
                moveToRelative(-5.22f, -4.21f)
                lineTo(14.8f, 9f)
                horizontalLineTo(9.18f)
                lineToRelative(2.81f, -4.21f)
                close()
                moveTo(12f, 17f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _ShoppingBasket!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBasket: ImageVector? = null
