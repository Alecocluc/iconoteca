package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Drop: ImageVector
    get() {
        if (_Drop != null) {
            return _Drop!!
        }
        _Drop = ImageVector.Builder(
            name = "Drop",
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
                curveTo(50.85f, 77.43f, 36f, 111.62f, 36f, 144f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                curveTo(220f, 66.64f, 138.36f, 8.6f, 134.88f, 6.17f)
                close()
                moveTo(128f, 212f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, -68f, -68f)
                curveToRelative(0f, -33.31f, 20f, -63.37f, 36.7f, -82.71f)
                arcTo(249.35f, 249.35f, 0f, false, true, 128f, 31.11f)
                arcToRelative(249.35f, 249.35f, 0f, false, true, 31.3f, 30.18f)
                curveTo(176f, 80.63f, 196f, 110.69f, 196f, 144f)
                arcTo(68.07f, 68.07f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(49.62f, -52.4f)
                arcToRelative(52f, 52f, 0f, false, true, -34f, 34f)
                arcToRelative(12.2f, 12.2f, 0f, false, true, -3.6f, 0.55f)
                arcToRelative(12f, 12f, 0f, false, true, -3.6f, -23.45f)
                arcToRelative(28f, 28f, 0f, false, false, 18.32f, -18.32f)
                arcToRelative(12f, 12f, 0f, false, true, 22.9f, 7.2f)
                close()
            }
        }.build()
        return _Drop!!
    }

@Suppress("ObjectPropertyName")
private var _Drop: ImageVector? = null
