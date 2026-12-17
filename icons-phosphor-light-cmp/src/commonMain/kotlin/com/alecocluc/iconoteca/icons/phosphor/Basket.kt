package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Basket: ImageVector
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
                moveTo(134f, 120f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(237.88f, 97.85f)
                lineTo(224f, 201.85f)
                arcTo(14f, 14f, 0f, false, true, 210.13f, 214f)
                horizontalLineTo(45.87f)
                arcTo(14f, 14f, 0f, false, true, 32f, 201.85f)
                lineToRelative(-13.87f, -104f)
                arcTo(14f, 14f, 0f, false, true, 32f, 82f)
                horizontalLineTo(69.28f)
                lineToRelative(54.2f, -61.95f)
                arcToRelative(6f, 6f, 0f, false, true, 9f, 0f)
                lineToRelative(54.2f, 62f)
                horizontalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, true, 13.87f, 15.85f)
                close()
                moveTo(85.22f, 82f)
                horizontalLineToRelative(85.56f)
                lineTo(128f, 33.11f)
                close()
                moveTo(225.5f, 94.68f)
                arcTo(2f, 2f, 0f, false, false, 224f, 94f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, false, -1.51f, 0.68f)
                arcTo(2f, 2f, 0f, false, false, 30f, 96.26f)
                lineToRelative(13.86f, 104f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 1.73f)
                horizontalLineTo(210.13f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -1.73f)
                lineTo(226f, 96.26f)
                arcTo(1.93f, 1.93f, 0f, false, false, 225.5f, 94.68f)
                close()
                moveTo(181.4f, 114f)
                arcToRelative(6f, 6f, 0f, false, false, -6.57f, 5.37f)
                lineToRelative(-5.6f, 56f)
                arcTo(6f, 6f, 0f, false, false, 174.6f, 182f)
                lineToRelative(0.61f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -5.4f)
                lineToRelative(5.6f, -56f)
                arcTo(6f, 6f, 0f, false, false, 181.4f, 114f)
                close()
                moveTo(81.17f, 119.4f)
                arcToRelative(6f, 6f, 0f, false, false, -11.94f, 1.2f)
                lineToRelative(5.6f, 56f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 5.4f)
                lineToRelative(0.61f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 5.37f, -6.57f)
                close()
            }
        }.build()
        return _Basket!!
    }

@Suppress("ObjectPropertyName")
private var _Basket: ImageVector? = null
