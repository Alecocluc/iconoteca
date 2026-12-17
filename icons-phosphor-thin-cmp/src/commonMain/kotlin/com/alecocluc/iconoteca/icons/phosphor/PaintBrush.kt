package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PaintBrush: ImageVector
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
                moveTo(224f, 28f)
                curveToRelative(-20.29f, 0f, -43.16f, 11.24f, -68f, 33.4f)
                curveToRelative(-18.47f, 16.49f, -34.39f, 35.83f, -45f, 49.93f)
                arcTo(56f, 56f, 0f, false, false, 36f, 164f)
                curveToRelative(0f, 33.22f, -21.26f, 48f, -22.22f, 48.68f)
                arcTo(4f, 4f, 0f, false, false, 16f, 220f)
                horizontalLineTo(92f)
                arcToRelative(56f, 56f, 0f, false, false, 52.67f, -75f)
                curveToRelative(14.11f, -10.63f, 33.44f, -26.55f, 49.93f, -45f)
                curveTo(216.76f, 75.16f, 228f, 52.29f, 228f, 32f)
                arcTo(4f, 4f, 0f, false, false, 224f, 28f)
                close()
                moveTo(92f, 212f)
                horizontalLineTo(26.35f)
                curveTo(33.91f, 203.69f, 44f, 188.08f, 44f, 164f)
                arcToRelative(48f, 48f, 0f, true, true, 48f, 48f)
                close()
                moveToRelative(26.52f, -97.31f)
                curveToRelative(4.13f, -5.44f, 9.32f, -12f, 15.29f, -18.9f)
                arcToRelative(80.08f, 80.08f, 0f, false, true, 26.4f, 26.4f)
                curveToRelative(-6.94f, 6f, -13.46f, 11.16f, -18.9f, 15.29f)
                arcTo(56.32f, 56.32f, 0f, false, false, 118.52f, 114.69f)
                close()
                moveToRelative(47.77f, 2.14f)
                arcToRelative(88.17f, 88.17f, 0f, false, false, -27.12f, -27.12f)
                curveTo(161f, 65.43f, 191.26f, 38.63f, 219.82f, 36.18f)
                curveTo(217.37f, 64.74f, 190.57f, 95f, 166.29f, 116.83f)
                close()
            }
        }.build()
        return _PaintBrush!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush: ImageVector? = null
