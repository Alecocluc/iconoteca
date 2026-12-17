package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShoppingCartSimple: ImageVector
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
                moveTo(92f, 216f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 92f, 216f)
                close()
                moveToRelative(92f, -12f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 184f, 204f)
                close()
                moveTo(227.82f, 73.18f)
                lineToRelative(-28.52f, 92.7f)
                arcTo(19.9f, 19.9f, 0f, false, true, 180.18f, 180f)
                horizontalLineTo(84.07f)
                arcToRelative(20.08f, 20.08f, 0f, false, true, -19.23f, -14.51f)
                lineTo(28.67f, 38.9f)
                arcTo(4f, 4f, 0f, false, false, 24.82f, 36f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(24.82f)
                arcToRelative(12.05f, 12.05f, 0f, false, true, 11.54f, 8.7f)
                lineTo(45.3f, 68f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, 3.82f, 5.18f)
                close()
                moveTo(218.58f, 76f)
                horizontalLineToRelative(-171f)
                lineToRelative(24.94f, 87.3f)
                arcTo(12.05f, 12.05f, 0f, false, false, 84.07f, 172f)
                horizontalLineToRelative(96.11f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, 11.47f, -8.47f)
                close()
            }
        }.build()
        return _ShoppingCartSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCartSimple: ImageVector? = null
