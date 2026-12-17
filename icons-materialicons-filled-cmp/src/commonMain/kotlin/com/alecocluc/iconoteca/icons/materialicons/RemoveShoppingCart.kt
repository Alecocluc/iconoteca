package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.RemoveShoppingCart: ImageVector
    get() {
        if (_RemoveShoppingCart != null) {
            return _RemoveShoppingCart!!
        }
        _RemoveShoppingCart = ImageVector.Builder(
            name = "RemoveShoppingCart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.73f, 22.73f)
                lineTo(2.77f, 2.77f)
                lineTo(2f, 2f)
                lineToRelative(-0.73f, -0.73f)
                lineTo(0f, 2.54f)
                lineToRelative(4.39f, 4.39f)
                lineToRelative(2.21f, 4.66f)
                lineToRelative(-1.35f, 2.45f)
                curveToRelative(-0.16f, 0.28f, -0.25f, 0.61f, -0.25f, 0.96f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7.46f)
                lineToRelative(1.38f, 1.38f)
                arcTo(1.997f, 1.997f, 0f, false, false, 17f, 22f)
                curveToRelative(0.67f, 0f, 1.26f, -0.33f, 1.62f, -0.84f)
                lineTo(21.46f, 24f)
                lineToRelative(1.27f, -1.27f)
                close()
                moveTo(7.42f, 15f)
                curveToRelative(-0.14f, 0f, -0.25f, -0.11f, -0.25f, -0.25f)
                lineToRelative(0.03f, -0.12f)
                lineToRelative(0.9f, -1.63f)
                horizontalLineToRelative(2.36f)
                lineToRelative(2f, 2f)
                horizontalLineTo(7.42f)
                close()
                moveToRelative(8.13f, -2f)
                curveToRelative(0.75f, 0f, 1.41f, -0.41f, 1.75f, -1.03f)
                lineToRelative(3.58f, -6.49f)
                arcTo(1.003f, 1.003f, 0f, false, false, 20f, 4f)
                horizontalLineTo(6.54f)
                lineToRelative(9.01f, 9f)
                close()
                moveTo(7f, 18f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                reflectiveCurveTo(5.9f, 22f, 7f, 22f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _RemoveShoppingCart!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveShoppingCart: ImageVector? = null
