package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Basket: ImageVector
    get() {
        if (_Basket != null) {
            return _Basket!!
        }
        _Basket = ImageVector.Builder(
            name = "Basket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 120f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(235.89f, 97.59f)
                lineTo(222f, 201.59f)
                arcTo(12f, 12f, 0f, false, true, 210.13f, 212f)
                horizontalLineTo(45.87f)
                arcTo(12f, 12f, 0f, false, true, 34f, 201.59f)
                lineToRelative(-13.86f, -104f)
                arcTo(12f, 12f, 0f, false, true, 32f, 84f)
                horizontalLineTo(70.18f)
                lineTo(125f, 21.37f)
                arcToRelative(4f, 4f, 0f, false, true, 6f, 0f)
                lineTo(185.82f, 84f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, true, 11.89f, 13.59f)
                close()
                moveTo(80.81f, 84f)
                horizontalLineToRelative(94.38f)
                lineTo(128f, 30.07f)
                close()
                moveTo(227f, 93.36f)
                arcTo(3.94f, 3.94f, 0f, false, false, 224f, 92f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4.52f)
                lineToRelative(13.86f, 104f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 3.47f)
                horizontalLineTo(210.13f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -3.47f)
                lineTo(228f, 96.53f)
                arcTo(3.94f, 3.94f, 0f, false, false, 227f, 93.36f)
                close()
                moveTo(181.2f, 116f)
                arcToRelative(4f, 4f, 0f, false, false, -4.38f, 3.58f)
                lineToRelative(-5.6f, 56f)
                arcTo(4f, 4f, 0f, false, false, 174.8f, 180f)
                lineToRelative(0.41f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -3.6f)
                lineToRelative(5.6f, -56f)
                arcTo(4f, 4f, 0f, false, false, 181.2f, 116f)
                close()
                moveTo(74.8f, 116f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 4.38f)
                lineToRelative(5.6f, 56f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 3.6f)
                lineToRelative(0.41f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, -4.38f)
                lineToRelative(-5.6f, -56f)
                arcTo(4f, 4f, 0f, false, false, 74.8f, 116f)
                close()
            }
        }.build()
        return _Basket!!
    }

@Suppress("ObjectPropertyName")
private var _Basket: ImageVector? = null
