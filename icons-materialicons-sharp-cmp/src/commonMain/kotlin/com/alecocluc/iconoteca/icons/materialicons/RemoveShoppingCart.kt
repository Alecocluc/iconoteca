package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.RemoveShoppingCart: ImageVector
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
                moveTo(1.41f, 1.13f)
                lineTo(0f, 2.54f)
                lineToRelative(4.39f, 4.39f)
                lineToRelative(2.21f, 4.66f)
                lineTo(3.62f, 17f)
                horizontalLineToRelative(10.84f)
                lineToRelative(1.38f, 1.38f)
                arcTo(1.997f, 1.997f, 0f, false, false, 17f, 22f)
                curveToRelative(0.67f, 0f, 1.26f, -0.33f, 1.62f, -0.84f)
                lineTo(21.46f, 24f)
                lineToRelative(1.41f, -1.41f)
                lineTo(1.41f, 1.13f)
                close()
                moveTo(7f, 15f)
                lineToRelative(1.1f, -2f)
                horizontalLineToRelative(2.36f)
                lineToRelative(2f, 2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(9.05f, -2.06f)
                horizontalLineToRelative(0.73f)
                lineTo(21.7f, 4f)
                horizontalLineTo(7.12f)
                lineToRelative(8.93f, 8.94f)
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
