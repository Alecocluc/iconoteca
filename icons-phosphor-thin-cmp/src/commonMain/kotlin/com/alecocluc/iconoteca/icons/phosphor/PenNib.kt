package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PenNib: ImageVector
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
                moveTo(236f, 100.68f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, -3.51f, -8.48f)
                lineTo(163.8f, 23.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(117.78f, 52.56f)
                lineTo(58.92f, 74.63f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, -7.63f, 9.26f)
                lineTo(28.05f, 223.34f)
                arcTo(4f, 4f, 0f, false, false, 32f, 228f)
                arcToRelative(4.89f, 4.89f, 0f, false, false, 0.66f, -0.05f)
                lineTo(172.1f, 204.7f)
                arcToRelative(12f, 12f, 0f, false, false, 9.27f, -7.62f)
                lineToRelative(22.07f, -58.86f)
                lineToRelative(29f, -29f)
                arcTo(11.92f, 11.92f, 0f, false, false, 236f, 100.68f)
                close()
                moveToRelative(-62.12f, 93.59f)
                arcToRelative(4f, 4f, 0f, false, true, -3.09f, 2.54f)
                lineTo(43.66f, 218f)
                lineToRelative(58.45f, -58.45f)
                arcToRelative(24f, 24f, 0f, true, false, -5.66f, -5.66f)
                lineTo(38f, 212.35f)
                lineTo(59.19f, 85.21f)
                arcToRelative(4f, 4f, 0f, false, true, 2.54f, -3.09f)
                lineTo(119f, 60.64f)
                lineTo(195.35f, 137f)
                close()
                moveTo(100f, 140f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 100f, 140f)
                close()
                moveToRelative(126.83f, -36.49f)
                lineTo(200f, 130.34f)
                lineTo(125.66f, 56f)
                lineToRelative(26.82f, -26.82f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(68.69f, 68.69f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.65f)
                close()
            }
        }.build()
        return _PenNib!!
    }

@Suppress("ObjectPropertyName")
private var _PenNib: ImageVector? = null
