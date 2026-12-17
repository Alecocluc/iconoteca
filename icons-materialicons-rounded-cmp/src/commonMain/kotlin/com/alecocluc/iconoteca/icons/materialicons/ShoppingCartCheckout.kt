package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ShoppingCartCheckout: ImageVector
    get() {
        if (_ShoppingCartCheckout != null) {
            return _ShoppingCartCheckout!!
        }
        _ShoppingCartCheckout = ImageVector.Builder(
            name = "ShoppingCartCheckout",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 18f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                reflectiveCurveTo(5.9f, 22f, 7f, 22f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(10f, 0f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                reflectiveCurveToRelative(0.89f, 2f, 1.99f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(2f, -2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(7f)
                lineToRelative(1.1f, -2f)
                horizontalLineToRelative(7.45f)
                curveToRelative(0.75f, 0f, 1.41f, -0.41f, 1.75f, -1.03f)
                lineToRelative(3.24f, -6.14f)
                arcToRelative(0.998f, 0.998f, 0f, false, false, -0.4f, -1.34f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.36f, 0.41f)
                lineTo(15.55f, 11f)
                horizontalLineTo(8.53f)
                lineTo(4.54f, 2.57f)
                arcToRelative(0.993f, 0.993f, 0f, false, false, -0.9f, -0.57f)
                horizontalLineTo(2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                lineToRelative(3.6f, 7.59f)
                lineToRelative(-1.35f, 2.44f)
                curveTo(4.52f, 15.37f, 5.48f, 17f, 7f, 17f)
                horizontalLineToRelative(11f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                close()
                moveTo(11.29f, 2.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                lineToRelative(2.59f, 2.59f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                lineTo(12.7f, 9.3f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, -1.41f)
                lineToRelative(0.88f, -0.89f)
                horizontalLineTo(9f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(3.17f)
                lineToRelative(-0.88f, -0.88f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                close()
            }
        }.build()
        return _ShoppingCartCheckout!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCartCheckout: ImageVector? = null
