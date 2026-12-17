package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShoppingBasket: ImageVector
    get() {
        if (_ShoppingBasket != null) {
            return _ShoppingBasket!!
        }
        _ShoppingBasket = ImageVector.Builder(
            name = "ShoppingBasket",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 0f)
                curveToRelative(6.6f, 0f, 12.9f, 2.7f, 17.4f, 7.5f)
                lineToRelative(144f, 152f)
                lineToRelative(0.5f, 0.5f)
                lineToRelative(78.1f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                curveToRelative(0f, 14.5f, -9.6f, 26.7f, -22.8f, 30.7f)
                lineTo(491.1f, 429.9f)
                curveToRelative(-6.5f, 29.3f, -32.5f, 50.1f, -62.5f, 50.1f)
                lineToRelative(-281.3f, 0f)
                curveToRelative(-30f, 0f, -56f, -20.8f, -62.5f, -50.1f)
                lineToRelative(-46f, -207.2f)
                curveToRelative(-13.2f, -3.9f, -22.8f, -16.2f, -22.8f, -30.7f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(78.1f, 0f)
                lineToRelative(0.5f, -0.5f)
                lineToRelative(144f, -152f)
                curveTo(275.1f, 2.7f, 281.4f, 0f, 288f, 0f)
                close()
                moveToRelative(0f, 58.9f)
                lineTo(192.2f, 160f)
                lineTo(383.8f, 160f)
                lineTo(288f, 58.9f)
                close()
                moveTo(208f, 264f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -112f)
                close()
                moveToRelative(80f, -24f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
                moveToRelative(128f, 24f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -112f)
                close()
            }
        }.build()
        return _ShoppingBasket!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBasket: ImageVector? = null
