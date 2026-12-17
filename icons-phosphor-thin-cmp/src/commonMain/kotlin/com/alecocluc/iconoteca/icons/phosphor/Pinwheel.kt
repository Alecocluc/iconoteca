package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Pinwheel: ImageVector
    get() {
        if (_Pinwheel != null) {
            return _Pinwheel!!
        }
        _Pinwheel = ImageVector.Builder(
            name = "Pinwheel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226.83f, 221.17f)
                lineTo(173.35f, 167.7f)
                arcToRelative(56.83f, 56.83f, 0f, false, false, 9.79f, -2.6f)
                arcToRelative(56f, 56f, 0f, false, false, 33.47f, -71.77f)
                arcToRelative(4f, 4f, 0f, false, false, -5.13f, -2.39f)
                lineToRelative(-55.31f, 20.13f)
                arcToRelative(56.78f, 56.78f, 0f, false, false, 7.06f, -11.38f)
                arcToRelative(56f, 56f, 0f, false, false, -69.9f, -76.28f)
                arcToRelative(4f, 4f, 0f, false, false, -2.39f, 5.12f)
                lineToRelative(20.13f, 55.32f)
                arcToRelative(56.33f, 56.33f, 0f, false, false, -11.38f, -7.06f)
                arcToRelative(56f, 56f, 0f, false, false, -76.28f, 69.9f)
                arcTo(4f, 4f, 0f, false, false, 25.47f, 149f)
                arcToRelative(4f, 4f, 0f, false, false, 3.06f, 0.13f)
                lineTo(83.85f, 129f)
                arcToRelative(56f, 56f, 0f, false, false, 62.84f, 87.66f)
                arcToRelative(4f, 4f, 0f, false, false, 2.39f, -5.13f)
                lineTo(129f, 156.17f)
                arcToRelative(56.5f, 56.5f, 0f, false, false, 11.38f, 7.06f)
                arcToRelative(55.88f, 55.88f, 0f, false, false, 22.48f, 5.24f)
                lineToRelative(58.36f, 58.36f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                close()
                moveTo(99.88f, 29.71f)
                arcToRelative(48f, 48f, 0f, false, true, 32.72f, 89.9f)
                close()
                moveToRelative(25.21f, 92.67f)
                lineToRelative(-7.45f, 2.71f)
                lineToRelative(-2.72f, -7.45f)
                lineToRelative(7.46f, -2.72f)
                close()
                moveTo(29.71f, 140.14f)
                arcToRelative(48f, 48f, 0f, false, true, 89.9f, -32.72f)
                close()
                moveToRelative(110.43f, 70.17f)
                arcToRelative(48f, 48f, 0f, false, true, -32.72f, -89.9f)
                close()
                moveToRelative(24.29f, -49.82f)
                arcToRelative(48.08f, 48.08f, 0f, false, true, -44f, -27.89f)
                lineToRelative(89.9f, -32.72f)
                arcToRelative(48f, 48f, 0f, false, true, -45.79f, 60.61f)
                close()
            }
        }.build()
        return _Pinwheel!!
    }

@Suppress("ObjectPropertyName")
private var _Pinwheel: ImageVector? = null
