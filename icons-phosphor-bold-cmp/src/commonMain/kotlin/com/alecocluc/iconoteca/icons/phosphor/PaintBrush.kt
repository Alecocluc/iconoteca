package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PaintBrush: ImageVector
    get() {
        if (_PaintBrush != null) {
            return _PaintBrush!!
        }
        _PaintBrush = ImageVector.Builder(
            name = "PaintBrush",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                curveToRelative(-44.78f, 0f, -90f, 48.54f, -115.9f, 82f)
                arcToRelative(64f, 64f, 0f, false, false, -80f, 62f)
                curveToRelative(0f, 12f, -3.1f, 22.71f, -9.23f, 31.76f)
                arcTo(43f, 43f, 0f, false, true, 9.4f, 206.05f)
                arcToRelative(11.88f, 11.88f, 0f, false, false, -4.91f, 13.38f)
                arcTo(12.07f, 12.07f, 0f, false, false, 16.11f, 228f)
                horizontalLineToRelative(76f)
                arcTo(64f, 64f, 0f, false, false, 154f, 148f)
                curveTo(187.49f, 122.05f, 236f, 76.8f, 236f, 32f)
                close()
                moveTo(209.62f, 46.39f)
                curveToRelative(-4f, 12.92f, -13.15f, 27.49f, -26.92f, 42.91f)
                curveToRelative(-3f, 3.39f, -6.16f, 6.7f, -9.35f, 9.89f)
                arcToRelative(104.31f, 104.31f, 0f, false, false, -16.5f, -16.51f)
                curveToRelative(3.19f, -3.19f, 6.49f, -6.32f, 9.88f, -9.35f)
                curveTo(182.15f, 59.55f, 196.71f, 50.43f, 209.62f, 46.39f)
                close()
                moveTo(92.07f, 204f)
                horizontalLineTo(42f)
                arcToRelative(80.17f, 80.17f, 0f, false, false, 10.14f, -40f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, 40f)
                close()
                moveToRelative(38.18f, -91.32f)
                curveToRelative(3.12f, -3.93f, 6.55f, -8.09f, 10.23f, -12.35f)
                arcToRelative(80.52f, 80.52f, 0f, false, true, 15.23f, 15.24f)
                curveToRelative(-4.26f, 3.68f, -8.42f, 7.11f, -12.35f, 10.23f)
                arcTo(64.43f, 64.43f, 0f, false, false, 130.25f, 112.68f)
                close()
            }
        }.build()
        return _PaintBrush!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush: ImageVector? = null
