package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PenNib: ImageVector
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
                moveTo(235.31f, 89.36f)
                lineTo(166.63f, 20.68f)
                arcToRelative(16f, 16f, 0f, false, false, -22.63f, 0f)
                lineTo(115.56f, 49.12f)
                lineToRelative(-58f, 21.76f)
                arcTo(16f, 16f, 0f, false, false, 47.36f, 83.23f)
                lineTo(26.59f, 207.83f)
                arcToRelative(4f, 4f, 0f, false, false, 6.77f, 3.49f)
                lineToRelative(57f, -57f)
                arcToRelative(23.85f, 23.85f, 0f, false, true, -2.29f, -12.08f)
                arcToRelative(24f, 24f, 0f, true, true, 13.6f, 23.4f)
                lineToRelative(-57f, 57f)
                arcToRelative(4f, 4f, 0f, false, false, 3.49f, 6.77f)
                lineToRelative(124.61f, -20.77f)
                arcToRelative(16f, 16f, 0f, false, false, 12.35f, -10.16f)
                lineToRelative(21.77f, -58.07f)
                lineTo(235.31f, 112f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -22.63f)
                close()
                moveTo(200f, 124.68f)
                lineTo(131.32f, 56f)
                lineToRelative(24f, -24f)
                lineTo(224f, 100.68f)
                close()
            }
        }.build()
        return _PenNib!!
    }

@Suppress("ObjectPropertyName")
private var _PenNib: ImageVector? = null
