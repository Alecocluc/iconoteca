package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShoppingCart: ImageVector
    get() {
        if (_ShoppingCart != null) {
            return _ShoppingCart!!
        }
        _ShoppingCart = ImageVector.Builder(
            name = "ShoppingCart",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, -16f)
                curveTo(10.7f, -16f, 0f, -5.3f, 0f, 8f)
                reflectiveCurveTo(10.7f, 32f, 24f, 32f)
                lineToRelative(45.3f, 0f)
                curveToRelative(3.9f, 0f, 7.2f, 2.8f, 7.9f, 6.6f)
                lineToRelative(52.1f, 286.3f)
                curveToRelative(6.2f, 34.2f, 36f, 59.1f, 70.8f, 59.1f)
                lineTo(456f, 384f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-255.9f, 0f)
                curveToRelative(-11.6f, 0f, -21.5f, -8.3f, -23.6f, -19.7f)
                lineToRelative(-5.1f, -28.3f)
                lineToRelative(303.6f, 0f)
                curveToRelative(30.8f, 0f, 57.2f, -21.9f, 62.9f, -52.2f)
                lineTo(568.9f, 69.9f)
                curveTo(572.6f, 50.2f, 557.5f, 32f, 537.4f, 32f)
                lineToRelative(-412.7f, 0f)
                lineToRelative(-0.4f, -2f)
                curveToRelative(-4.8f, -26.6f, -28f, -46f, -55.1f, -46f)
                lineTo(24f, -16f)
                close()
                moveTo(208f, 512f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 96f)
                close()
                moveToRelative(224f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 96f)
                close()
            }
        }.build()
        return _ShoppingCart!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCart: ImageVector? = null
