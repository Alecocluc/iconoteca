package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Pizza: ImageVector
    get() {
        if (_Pizza != null) {
            return _Pizza!!
        }
        _Pizza = ImageVector.Builder(
            name = "Pizza",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.66f, 63.94f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, -5.44f, -7.43f)
                arcToRelative(197.51f, 197.51f, 0f, false, false, -204.44f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -4f, 16.47f)
                lineToRelative(96f, 157.27f)
                arcToRelative(12f, 12f, 0f, false, false, 20.54f, 0f)
                lineTo(234.25f, 73f)
                arcTo(11.9f, 11.9f, 0f, false, false, 235.66f, 63.94f)
                close()
                moveTo(58.59f, 118f)
                arcTo(28f, 28f, 0f, true, true, 86.25f, 163.3f)
                close()
                moveToRelative(94f, 73.41f)
                arcToRelative(28f, 28f, 0f, false, true, 29.15f, -47.76f)
                close()
                moveToRelative(33.33f, -54.61f)
                arcTo(35.66f, 35.66f, 0f, false, false, 168f, 132f)
                arcToRelative(36f, 36f, 0f, false, false, -19.56f, 66.22f)
                lineToRelative(-17f, 27.86f)
                arcToRelative(4f, 4f, 0f, false, true, -6.88f, 0f)
                lineToRelative(-34f, -55.67f)
                arcToRelative(36f, 36f, 0f, true, false, -36.33f, -59.54f)
                lineTo(43.33f, 93f)
                arcToRelative(156f, 156f, 0f, false, true, 169.34f, 0f)
                close()
                moveToRelative(41.48f, -68f)
                lineTo(216.85f, 86.14f)
                arcToRelative(164.07f, 164.07f, 0f, false, false, -177.7f, 0f)
                lineTo(28.58f, 68.81f)
                arcToRelative(3.9f, 3.9f, 0f, false, true, -0.46f, -3f)
                arcToRelative(4f, 4f, 0f, false, true, 1.82f, -2.48f)
                arcToRelative(189.47f, 189.47f, 0f, false, true, 196.12f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 1.82f, 2.48f)
                arcTo(3.9f, 3.9f, 0f, false, true, 227.42f, 68.81f)
                close()
            }
        }.build()
        return _Pizza!!
    }

@Suppress("ObjectPropertyName")
private var _Pizza: ImageVector? = null
