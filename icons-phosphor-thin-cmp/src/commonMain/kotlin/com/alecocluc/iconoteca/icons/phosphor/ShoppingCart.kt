package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShoppingCart: ImageVector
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
                moveTo(219.07f, 61.44f)
                arcTo(4f, 4f, 0f, false, false, 216f, 60f)
                horizontalLineTo(51.34f)
                lineTo(45.86f, 29.85f)
                arcTo(12f, 12f, 0f, false, false, 34.05f, 20f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(18f)
                arcTo(4f, 4f, 0f, false, true, 38f, 31.28f)
                lineToRelative(25.5f, 140.3f)
                arcTo(20f, 20f, 0f, false, false, 71f, 183.85f)
                arcTo(24f, 24f, 0f, true, false, 101.87f, 188f)
                horizontalLineToRelative(60.26f)
                arcTo(24f, 24f, 0f, true, false, 180f, 180f)
                horizontalLineTo(83.17f)
                arcToRelative(12f, 12f, 0f, false, true, -11.8f, -9.85f)
                lineToRelative(-4f, -22.15f)
                horizontalLineTo(188.1f)
                arcToRelative(20f, 20f, 0f, false, false, 19.68f, -16.42f)
                lineToRelative(12.16f, -66.86f)
                arcTo(4f, 4f, 0f, false, false, 219.07f, 61.44f)
                close()
                moveTo(100f, 204f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 100f, 204f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 196f, 204f)
                close()
                moveToRelative(3.91f, -73.85f)
                arcTo(12f, 12f, 0f, false, true, 188.1f, 140f)
                horizontalLineTo(65.88f)
                lineTo(52.79f, 68f)
                horizontalLineTo(211.21f)
                close()
            }
        }.build()
        return _ShoppingCart!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCart: ImageVector? = null
