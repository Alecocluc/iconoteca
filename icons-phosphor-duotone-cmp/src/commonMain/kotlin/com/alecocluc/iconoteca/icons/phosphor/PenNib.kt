package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PenNib: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(120f, 56f)
                lineTo(60.32f, 78.38f)
                arcToRelative(8f, 8f, 0f, false, false, -5.08f, 6.17f)
                lineTo(32f, 224f)
                lineToRelative(139.45f, -23.24f)
                arcToRelative(8f, 8f, 0f, false, false, 6.17f, -5.08f)
                lineTo(200f, 136f)
                close()
                moveToRelative(-4f, 104f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 116f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 100.68f)
                arcToRelative(15.86f, 15.86f, 0f, false, false, -4.69f, -11.31f)
                lineTo(166.63f, 20.68f)
                arcToRelative(16f, 16f, 0f, false, false, -22.63f, 0f)
                lineTo(115.57f, 49.11f)
                lineToRelative(-58f, 21.77f)
                arcTo(16.06f, 16.06f, 0f, false, false, 47.35f, 83.23f)
                lineTo(24.11f, 222.68f)
                arcTo(8f, 8f, 0f, false, false, 32f, 232f)
                arcToRelative(8.4f, 8.4f, 0f, false, false, 1.32f, -0.11f)
                lineToRelative(139.44f, -23.24f)
                arcToRelative(16f, 16f, 0f, false, false, 12.35f, -10.17f)
                lineToRelative(21.77f, -58f)
                lineTo(235.31f, 112f)
                arcTo(15.87f, 15.87f, 0f, false, false, 240f, 100.68f)
                close()
                moveToRelative(-69.87f, 92.19f)
                lineTo(55.32f, 212f)
                lineToRelative(47.37f, -47.37f)
                arcToRelative(28f, 28f, 0f, true, false, -11.32f, -11.32f)
                lineTo(44f, 200.7f)
                lineTo(63.13f, 85.86f)
                lineTo(118f, 65.29f)
                lineTo(190.7f, 138f)
                close()
                moveTo(104f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 104f, 140f)
                close()
                moveToRelative(96f, -15.32f)
                lineTo(131.31f, 56f)
                lineToRelative(24f, -24f)
                lineTo(224f, 100.68f)
                close()
            }
        }.build()
        return _PenNib!!
    }

@Suppress("ObjectPropertyName")
private var _PenNib: ImageVector? = null
