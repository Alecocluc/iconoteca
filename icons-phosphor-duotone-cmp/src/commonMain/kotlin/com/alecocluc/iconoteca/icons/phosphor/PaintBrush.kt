package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PaintBrush: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 32f)
                curveToRelative(0f, 32.81f, -31.64f, 67.43f, -58.64f, 91.05f)
                arcTo(84.39f, 84.39f, 0f, false, false, 133f, 90.64f)
                curveTo(156.57f, 63.64f, 191.19f, 32f, 224f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                curveToRelative(-44.08f, 0f, -89.31f, 49.71f, -114.43f, 82.63f)
                arcTo(60f, 60f, 0f, false, false, 32f, 164f)
                curveToRelative(0f, 30.88f, -19.54f, 44.73f, -20.47f, 45.37f)
                arcTo(8f, 8f, 0f, false, false, 16f, 224f)
                horizontalLineTo(92f)
                arcToRelative(60f, 60f, 0f, false, false, 57.37f, -77.57f)
                curveTo(182.3f, 121.31f, 232f, 76.08f, 232f, 32f)
                close()
                moveTo(92f, 208f)
                horizontalLineTo(34.63f)
                curveTo(41.38f, 198.41f, 48f, 183.92f, 48f, 164f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, 44f)
                close()
                moveToRelative(32.42f, -94.45f)
                quadToRelative(5.14f, -6.66f, 10.09f, -12.55f)
                arcTo(76.23f, 76.23f, 0f, false, true, 155f, 121.49f)
                quadToRelative(-5.9f, 4.94f, -12.55f, 10.09f)
                arcTo(60.54f, 60.54f, 0f, false, false, 124.42f, 113.55f)
                close()
                moveToRelative(42.7f, -2.68f)
                arcToRelative(92.57f, 92.57f, 0f, false, false, -22f, -22f)
                curveToRelative(31.78f, -34.53f, 55.75f, -45f, 69.9f, -47.91f)
                curveTo(212.17f, 55.12f, 201.65f, 79.09f, 167.12f, 110.87f)
                close()
            }
        }.build()
        return _PaintBrush!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush: ImageVector? = null
