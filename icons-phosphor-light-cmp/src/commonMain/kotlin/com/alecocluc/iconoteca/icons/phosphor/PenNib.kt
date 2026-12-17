package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PenNib: ImageVector
    get() {
        if (_PenNib != null) {
            return _PenNib!!
        }
        _PenNib = ImageVector.Builder(
            name = "PenNib",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 100.68f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -4.1f, -9.9f)
                lineTo(165.21f, 22.1f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineTo(116.68f, 50.83f)
                lineTo(58.22f, 72.76f)
                arcToRelative(14f, 14f, 0f, false, false, -8.9f, 10.8f)
                lineTo(26.08f, 223f)
                arcTo(6f, 6f, 0f, false, false, 32f, 230f)
                arcToRelative(6.61f, 6.61f, 0f, false, false, 1f, -0.08f)
                lineToRelative(139.44f, -23.24f)
                arcToRelative(14f, 14f, 0f, false, false, 10.81f, -8.9f)
                lineToRelative(21.92f, -58.46f)
                lineToRelative(28.74f, -28.74f)
                arcTo(13.92f, 13.92f, 0f, false, false, 238f, 100.68f)
                close()
                moveToRelative(-66f, 92.89f)
                arcToRelative(2f, 2f, 0f, false, true, -1.54f, 1.27f)
                lineTo(49.49f, 215f)
                lineToRelative(52.87f, -52.88f)
                arcToRelative(26f, 26f, 0f, true, false, -8.48f, -8.48f)
                lineTo(41f, 206.53f)
                lineToRelative(20.17f, -121f)
                arcTo(2f, 2f, 0f, false, true, 62.43f, 84f)
                lineToRelative(56.06f, -21f)
                lineTo(193f, 137.51f)
                close()
                moveTo(102f, 140f)
                arcToRelative(14f, 14f, 0f, true, true, 14f, 14f)
                arcTo(14f, 14f, 0f, false, true, 102f, 140f)
                close()
                moveToRelative(123.41f, -37.9f)
                lineTo(200f, 127.51f)
                lineTo(128.48f, 56f)
                lineTo(153.9f, 30.58f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(68.68f, 68.69f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.83f)
                close()
            }
        }.build()
        return _PenNib!!
    }

@Suppress("ObjectPropertyName")
private var _PenNib: ImageVector? = null
