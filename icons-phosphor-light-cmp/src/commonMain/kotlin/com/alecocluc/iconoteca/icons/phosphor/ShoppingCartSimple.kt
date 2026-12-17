package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShoppingCartSimple: ImageVector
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
                moveTo(94f, 216f)
                arcToRelative(14f, 14f, 0f, true, true, -14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 94f, 216f)
                close()
                moveToRelative(90f, -14f)
                arcToRelative(14f, 14f, 0f, true, false, 14f, 14f)
                arcTo(14f, 14f, 0f, false, false, 184f, 202f)
                close()
                moveTo(229.73f, 73.76f)
                lineToRelative(-28.52f, 92.71f)
                arcToRelative(21.89f, 21.89f, 0f, false, true, -21f, 15.53f)
                horizontalLineTo(84.07f)
                arcToRelative(22.1f, 22.1f, 0f, false, true, -21.16f, -16f)
                lineTo(26.75f, 39.45f)
                arcTo(2f, 2f, 0f, false, false, 24.82f, 38f)
                horizontalLineTo(8f)
                arcTo(6f, 6f, 0f, false, true, 8f, 26f)
                horizontalLineTo(24.82f)
                arcTo(14.05f, 14.05f, 0f, false, true, 38.28f, 36.15f)
                lineTo(46.81f, 66f)
                horizontalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, true, 5.73f, 7.76f)
                close()
                moveTo(215.88f, 78f)
                horizontalLineTo(50.24f)
                lineToRelative(24.21f, 84.75f)
                arcTo(10f, 10f, 0f, false, false, 84.07f, 170f)
                horizontalLineToRelative(96.11f)
                arcToRelative(10f, 10f, 0f, false, false, 9.56f, -7.06f)
                close()
            }
        }.build()
        return _ShoppingCartSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCartSimple: ImageVector? = null
