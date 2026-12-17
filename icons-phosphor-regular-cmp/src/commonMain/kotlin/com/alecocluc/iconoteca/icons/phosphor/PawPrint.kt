package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.PawPrint: ImageVector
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
                moveTo(212f, 80f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 212f, 80f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 212f, 120f)
                close()
                moveTo(72f, 108f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 72f, 108f)
                close()
                moveTo(44f, 120f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 44f, 120f)
                close()
                moveTo(92f, 88f)
                arcTo(28f, 28f, 0f, true, false, 64f, 60f)
                arcTo(28f, 28f, 0f, false, false, 92f, 88f)
                close()
                moveToRelative(0f, -40f)
                arcTo(12f, 12f, 0f, true, true, 80f, 60f)
                arcTo(12f, 12f, 0f, false, true, 92f, 48f)
                close()
                moveToRelative(72f, 40f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 164f, 88f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 48f)
                close()
                moveToRelative(23.12f, 100.86f)
                arcToRelative(35.3f, 35.3f, 0f, false, true, -16.87f, -21.14f)
                arcToRelative(44f, 44f, 0f, false, false, -84.5f, 0f)
                arcTo(35.25f, 35.25f, 0f, false, true, 69f, 148.82f)
                arcTo(40f, 40f, 0f, false, false, 88f, 224f)
                arcToRelative(39.48f, 39.48f, 0f, false, false, 15.52f, -3.13f)
                arcToRelative(64.09f, 64.09f, 0f, false, true, 48.87f, 0f)
                arcToRelative(40f, 40f, 0f, false, false, 34.73f, -72f)
                close()
                moveTo(168f, 208f)
                arcToRelative(24f, 24f, 0f, false, true, -9.45f, -1.93f)
                arcToRelative(80.14f, 80.14f, 0f, false, false, -61.19f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, -20.71f, -43.26f)
                arcToRelative(51.22f, 51.22f, 0f, false, false, 24.46f, -30.67f)
                arcToRelative(28f, 28f, 0f, false, true, 53.78f, 0f)
                arcToRelative(51.27f, 51.27f, 0f, false, false, 24.53f, 30.71f)
                arcTo(24f, 24f, 0f, false, true, 168f, 208f)
                close()
            }
        }.build()
        return _PawPrint!!
    }

@Suppress("ObjectPropertyName")
private var _PawPrint: ImageVector? = null
