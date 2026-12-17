package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ShoppingCartSimple: ImageVector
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
                moveTo(96f, 216f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 96f, 216f)
                close()
                moveToRelative(88f, -16f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 184f, 200f)
                close()
                moveTo(230.44f, 67.25f)
                arcTo(8f, 8f, 0f, false, false, 224f, 64f)
                horizontalLineTo(48.32f)
                lineTo(40.21f, 35.6f)
                arcTo(16.08f, 16.08f, 0f, false, false, 24.82f, 24f)
                horizontalLineTo(8f)
                arcTo(8f, 8f, 0f, false, false, 8f, 40f)
                horizontalLineTo(24.82f)
                lineTo(61f, 166.59f)
                arcTo(24.11f, 24.11f, 0f, false, false, 84.07f, 184f)
                horizontalLineToRelative(96.11f)
                arcToRelative(23.89f, 23.89f, 0f, false, false, 22.94f, -16.94f)
                lineToRelative(28.53f, -92.71f)
                arcTo(8f, 8f, 0f, false, false, 230.44f, 67.25f)
                close()
            }
        }.build()
        return _ShoppingCartSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCartSimple: ImageVector? = null
