package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShoppingCartSimple: ImageVector
    get() {
        if (_ShoppingCartSimple != null) {
            return _ShoppingCartSimple!!
        }
        _ShoppingCartSimple = ImageVector.Builder(
            name = "ShoppingCartSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 216f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 100f, 216f)
                close()
                moveToRelative(84f, -20f)
                arcToRelative(20f, 20f, 0f, true, false, 20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 184f, 196f)
                close()
                moveTo(235.47f, 75.53f)
                lineToRelative(-27.29f, 88.7f)
                arcTo(27.87f, 27.87f, 0f, false, true, 181.41f, 184f)
                horizontalLineTo(82.93f)
                arcTo(28.13f, 28.13f, 0f, false, true, 56f, 163.69f)
                lineTo(21.81f, 44f)
                horizontalLineTo(12f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(24.82f)
                arcTo(20.08f, 20.08f, 0f, false, true, 44.05f, 34.51f)
                lineTo(51.34f, 60f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, true, 11.47f, 15.53f)
                close()
                moveTo(207.75f, 84f)
                horizontalLineTo(58.19f)
                lineToRelative(20.89f, 73.1f)
                arcToRelative(4f, 4f, 0f, false, false, 3.85f, 2.9f)
                horizontalLineToRelative(98.48f)
                arcToRelative(4f, 4f, 0f, false, false, 3.83f, -2.82f)
                close()
            }
        }.build()
        return _ShoppingCartSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCartSimple: ImageVector? = null
