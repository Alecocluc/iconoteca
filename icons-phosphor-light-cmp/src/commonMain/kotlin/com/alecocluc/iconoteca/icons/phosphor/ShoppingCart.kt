package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShoppingCart: ImageVector
    get() {
        if (_ShoppingCart != null) {
            return _ShoppingCart!!
        }
        _ShoppingCart = ImageVector.Builder(
            name = "ShoppingCart",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.61f, 60.16f)
                arcTo(6f, 6f, 0f, false, false, 216f, 58f)
                horizontalLineTo(53f)
                lineTo(47.83f, 29.5f)
                arcTo(14f, 14f, 0f, false, false, 34.05f, 18f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(18f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 1.64f)
                lineToRelative(25.51f, 140.3f)
                arcToRelative(21.93f, 21.93f, 0f, false, false, 6.24f, 11.77f)
                arcTo(26f, 26f, 0f, true, false, 105.89f, 190f)
                horizontalLineToRelative(52.22f)
                arcTo(26f, 26f, 0f, true, false, 180f, 178f)
                horizontalLineTo(83.17f)
                arcToRelative(10f, 10f, 0f, false, true, -9.84f, -8.21f)
                lineTo(69.73f, 150f)
                horizontalLineTo(188.1f)
                arcToRelative(22f, 22f, 0f, false, false, 21.65f, -18.06f)
                lineTo(221.9f, 65.07f)
                arcTo(6f, 6f, 0f, false, false, 220.61f, 60.16f)
                close()
                moveTo(98f, 204f)
                arcToRelative(14f, 14f, 0f, true, true, -14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 98f, 204f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(14f, 14f, 0f, true, true, -14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 194f, 204f)
                close()
                moveToRelative(3.94f, -74.21f)
                arcTo(10f, 10f, 0f, false, true, 188.1f, 138f)
                horizontalLineTo(67.55f)
                lineTo(55.19f, 70f)
                horizontalLineTo(208.81f)
                close()
            }
        }.build()
        return _ShoppingCart!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCart: ImageVector? = null
