package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShoppingCart: ImageVector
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
                moveTo(225.21f, 56.31f)
                arcTo(12f, 12f, 0f, false, false, 216f, 52f)
                horizontalLineTo(58f)
                lineTo(53.73f, 28.42f)
                arcTo(20f, 20f, 0f, false, false, 34.05f, 12f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(30.71f)
                lineTo(55.62f, 173f)
                arcToRelative(28f, 28f, 0f, false, false, 4.07f, 10.21f)
                arcTo(32f, 32f, 0f, true, false, 115f, 196f)
                horizontalLineToRelative(34f)
                arcToRelative(32f, 32f, 0f, true, false, 31f, -24f)
                horizontalLineTo(83.17f)
                arcToRelative(4f, 4f, 0f, false, true, -3.93f, -3.28f)
                lineTo(76.92f, 156f)
                horizontalLineTo(188.1f)
                arcToRelative(28f, 28f, 0f, false, false, 27.55f, -23f)
                lineToRelative(12.16f, -66.86f)
                arcTo(12f, 12f, 0f, false, false, 225.21f, 56.31f)
                close()
                moveTo(92f, 204f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 92f, 204f)
                close()
                moveToRelative(88f, 8f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 180f, 212f)
                close()
                moveToRelative(12f, -83.28f)
                arcTo(4f, 4f, 0f, false, true, 188.1f, 132f)
                horizontalLineTo(72.56f)
                lineTo(62.38f, 76f)
                horizontalLineTo(201.62f)
                close()
            }
        }.build()
        return _ShoppingCart!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCart: ImageVector? = null
