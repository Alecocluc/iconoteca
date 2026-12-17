package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PawPrint: ImageVector
    get() {
        if (_PawPrint != null) {
            return _PawPrint!!
        }
        _PawPrint = ImageVector.Builder(
            name = "PawPrint",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 84f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 212f, 84f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 212f, 124f)
                close()
                moveTo(68f, 108f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 68f, 108f)
                close()
                moveTo(44f, 124f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 44f, 124f)
                close()
                moveTo(92f, 84f)
                arcTo(24f, 24f, 0f, true, false, 68f, 60f)
                arcTo(24f, 24f, 0f, false, false, 92f, 84f)
                close()
                moveToRelative(0f, -40f)
                arcTo(16f, 16f, 0f, true, true, 76f, 60f)
                arcTo(16f, 16f, 0f, false, true, 92f, 44f)
                close()
                moveToRelative(72f, 40f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, -24f)
                arcTo(24f, 24f, 0f, false, false, 164f, 84f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 164f, 44f)
                close()
                moveToRelative(21.18f, 108.36f)
                arcToRelative(39.32f, 39.32f, 0f, false, true, -18.77f, -23.52f)
                arcToRelative(40f, 40f, 0f, false, false, -76.82f, 0f)
                arcToRelative(39.3f, 39.3f, 0f, false, true, -18.73f, 23.51f)
                arcTo(36f, 36f, 0f, false, false, 102f, 217.17f)
                arcToRelative(68.14f, 68.14f, 0f, false, true, 51.95f, 0f)
                arcToRelative(36f, 36f, 0f, false, false, 31.23f, -64.79f)
                close()
                moveTo(168f, 212f)
                arcToRelative(27.8f, 27.8f, 0f, false, true, -11f, -2.23f)
                arcToRelative(76.16f, 76.16f, 0f, false, false, -58.11f, 0f)
                arcTo(27.72f, 27.72f, 0f, false, true, 88f, 212f)
                arcToRelative(28f, 28f, 0f, false, true, -13.29f, -52.65f)
                arcToRelative(47.23f, 47.23f, 0f, false, false, 22.56f, -28.29f)
                arcToRelative(32f, 32f, 0f, false, true, 61.46f, 0f)
                arcToRelative(47.26f, 47.26f, 0f, false, false, 22.6f, 28.3f)
                arcTo(28f, 28f, 0f, false, true, 168f, 212f)
                close()
            }
        }.build()
        return _PawPrint!!
    }

@Suppress("ObjectPropertyName")
private var _PawPrint: ImageVector? = null
