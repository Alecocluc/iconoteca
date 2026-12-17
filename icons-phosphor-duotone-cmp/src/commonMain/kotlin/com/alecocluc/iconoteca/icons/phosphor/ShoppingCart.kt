package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShoppingCart: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 64f)
                lineToRelative(-12.16f, 66.86f)
                arcTo(16f, 16f, 0f, false, true, 188.1f, 144f)
                horizontalLineTo(62.55f)
                lineTo(48f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.14f, 58.87f)
                arcTo(8f, 8f, 0f, false, false, 216f, 56f)
                horizontalLineTo(54.68f)
                lineTo(49.79f, 29.14f)
                arcTo(16f, 16f, 0f, false, false, 34.05f, 16f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(18f)
                lineTo(59.56f, 172.29f)
                arcToRelative(24f, 24f, 0f, false, false, 5.33f, 11.27f)
                arcToRelative(28f, 28f, 0f, true, false, 44.4f, 8.44f)
                horizontalLineToRelative(45.42f)
                arcTo(27.75f, 27.75f, 0f, false, false, 152f, 204f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, -28f)
                horizontalLineTo(83.17f)
                arcToRelative(8f, 8f, 0f, false, true, -7.87f, -6.57f)
                lineTo(72.13f, 152f)
                horizontalLineToRelative(116f)
                arcToRelative(24f, 24f, 0f, false, false, 23.61f, -19.71f)
                lineToRelative(12.16f, -66.86f)
                arcTo(8f, 8f, 0f, false, false, 222.14f, 58.87f)
                close()
                moveTo(96f, 204f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 96f, 204f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 192f, 204f)
                close()
                moveToRelative(4f, -74.57f)
                arcTo(8f, 8f, 0f, false, true, 188.1f, 136f)
                horizontalLineTo(69.22f)
                lineTo(57.59f, 72f)
                horizontalLineTo(206.41f)
                close()
            }
        }.build()
        return _ShoppingCart!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCart: ImageVector? = null
