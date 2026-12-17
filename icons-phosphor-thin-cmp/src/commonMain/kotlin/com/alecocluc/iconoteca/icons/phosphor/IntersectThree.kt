package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.IntersectThree: ImageVector
    get() {
        if (_IntersectThree != null) {
            return _IntersectThree!!
        }
        _IntersectThree = ImageVector.Builder(
            name = "IntersectThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(191.69f, 98.3f)
                curveToRelative(0.2f, -2.07f, 0.31f, -4.17f, 0.31f, -6.3f)
                arcTo(64f, 64f, 0f, false, false, 64f, 92f)
                curveToRelative(0f, 2.13f, 0.11f, 4.23f, 0.31f, 6.3f)
                arcTo(64f, 64f, 0f, true, false, 128f, 208.88f)
                arcTo(64f, 64f, 0f, true, false, 191.69f, 98.3f)
                close()
                moveTo(72f, 92f)
                arcToRelative(56f, 56f, 0f, false, true, 112f, 0f)
                curveToRelative(0f, 1.07f, 0f, 2.13f, -0.1f, 3.18f)
                arcToRelative(63.84f, 63.84f, 0f, false, false, -55.9f, 7.94f)
                arcToRelative(63.84f, 63.84f, 0f, false, false, -55.9f, -7.94f)
                curveTo(72f, 94.13f, 72f, 93.07f, 72f, 92f)
                close()
                moveToRelative(76f, 64f)
                arcToRelative(55.88f, 55.88f, 0f, false, true, -20f, 42.85f)
                arcTo(55.88f, 55.88f, 0f, false, true, 108f, 156f)
                curveToRelative(0f, -1.07f, 0f, -2.13f, 0.1f, -3.18f)
                arcToRelative(63.86f, 63.86f, 0f, false, false, 39.8f, 0f)
                curveTo(148f, 153.87f, 148f, 154.93f, 148f, 156f)
                close()
                moveToRelative(-20f, -8f)
                arcToRelative(55.63f, 55.63f, 0f, false, true, -18.86f, -3.28f)
                arcTo(56.06f, 56.06f, 0f, false, true, 128f, 113.15f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, 18.86f, 31.57f)
                arcTo(55.63f, 55.63f, 0f, false, true, 128f, 148f)
                close()
                moveToRelative(-26.3f, -6.58f)
                arcToRelative(56.18f, 56.18f, 0f, false, true, -28.56f, -38.14f)
                arcToRelative(55.87f, 55.87f, 0f, false, true, 48.21f, 5f)
                arcTo(64.06f, 64.06f, 0f, false, false, 101.7f, 141.42f)
                close()
                moveToRelative(33f, -33.09f)
                arcToRelative(55.87f, 55.87f, 0f, false, true, 48.21f, -5f)
                arcToRelative(56.18f, 56.18f, 0f, false, true, -28.56f, 38.14f)
                arcTo(64.06f, 64.06f, 0f, false, false, 134.65f, 108.33f)
                close()
                moveTo(92f, 212f)
                arcTo(56f, 56f, 0f, false, true, 65.7f, 106.58f)
                arcToRelative(64.26f, 64.26f, 0f, false, false, 34.61f, 43.12f)
                curveToRelative(-0.2f, 2.07f, -0.31f, 4.17f, -0.31f, 6.3f)
                arcToRelative(63.87f, 63.87f, 0f, false, false, 21.35f, 47.67f)
                arcTo(55.71f, 55.71f, 0f, false, true, 92f, 212f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(55.71f, 55.71f, 0f, false, true, -29.35f, -8.33f)
                arcTo(63.87f, 63.87f, 0f, false, false, 156f, 156f)
                curveToRelative(0f, -2.13f, -0.11f, -4.23f, -0.31f, -6.3f)
                arcToRelative(64.26f, 64.26f, 0f, false, false, 34.61f, -43.12f)
                arcTo(56f, 56f, 0f, false, true, 164f, 212f)
                close()
            }
        }.build()
        return _IntersectThree!!
    }

@Suppress("ObjectPropertyName")
private var _IntersectThree: ImageVector? = null
