package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DropHalfBottom: ImageVector
    get() {
        if (_DropHalfBottom != null) {
            return _DropHalfBottom!!
        }
        _DropHalfBottom = ImageVector.Builder(
            name = "DropHalfBottom",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134.88f, 6.17f)
                arcToRelative(12f, 12f, 0f, false, false, -13.76f, 0f)
                arcToRelative(259f, 259f, 0f, false, false, -42.18f, 39f)
                curveTo(50.85f, 77.43f, 36f, 111.63f, 36f, 144f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                curveTo(220f, 66.64f, 138.36f, 8.6f, 134.88f, 6.17f)
                close()
                moveTo(191.61f, 168f)
                horizontalLineTo(64.39f)
                arcToRelative(67.1f, 67.1f, 0f, false, true, -3.9f, -16f)
                horizontalLineToRelative(135f)
                arcTo(67.1f, 67.1f, 0f, false, true, 191.61f, 168f)
                close()
                moveTo(96.7f, 61.29f)
                arcTo(249.35f, 249.35f, 0f, false, true, 128f, 31.11f)
                arcToRelative(249.35f, 249.35f, 0f, false, true, 31.3f, 30.18f)
                curveToRelative(14f, 16.19f, 30.27f, 39.89f, 35.2f, 66.71f)
                horizontalLineTo(61.5f)
                curveTo(66.43f, 101.18f, 82.69f, 77.48f, 96.7f, 61.29f)
                close()
                moveTo(128f, 212f)
                arcToRelative(67.78f, 67.78f, 0f, false, true, -48.12f, -20f)
                horizontalLineToRelative(96.24f)
                arcTo(67.78f, 67.78f, 0f, false, true, 128f, 212f)
                close()
            }
        }.build()
        return _DropHalfBottom!!
    }

@Suppress("ObjectPropertyName")
private var _DropHalfBottom: ImageVector? = null
