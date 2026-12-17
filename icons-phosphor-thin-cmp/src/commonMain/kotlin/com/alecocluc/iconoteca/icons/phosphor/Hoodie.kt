package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Hoodie: ImageVector
    get() {
        if (_Hoodie != null) {
            return _Hoodie!!
        }
        _Hoodie = ImageVector.Builder(
            name = "Hoodie",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.33f, 125.78f)
                lineTo(179f, 41.34f)
                arcToRelative(12f, 12f, 0f, false, false, -10f, -5.34f)
                horizontalLineTo(87f)
                arcToRelative(12f, 12f, 0f, false, false, -10f, 5.34f)
                lineTo(20.67f, 125.78f)
                arcToRelative(4f, 4f, 0f, false, false, -0.53f, 3.27f)
                lineToRelative(22.39f, 82.11f)
                arcTo(12f, 12f, 0f, false, false, 54.11f, 220f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(188f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(25.89f)
                arcToRelative(12f, 12f, 0f, false, false, 11.58f, -8.84f)
                lineToRelative(22.39f, -82.11f)
                arcTo(4f, 4f, 0f, false, false, 235.33f, 125.78f)
                close()
                moveTo(80f, 180f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(62.89f)
                lineToRelative(32f, 18.29f)
                verticalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(85.75f)
                lineToRelative(10f, 5.72f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 0f)
                lineToRelative(10f, -5.72f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(81.18f)
                lineToRelative(32f, -18.29f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                close()
                moveTo(83.62f, 45.78f)
                arcTo(4f, 4f, 0f, false, true, 87f, 44f)
                horizontalLineToRelative(82.1f)
                arcToRelative(4f, 4f, 0f, false, true, 3.33f, 1.78f)
                lineToRelative(5.91f, 8.87f)
                lineTo(128f, 83.39f)
                lineTo(77.71f, 54.65f)
                close()
                moveTo(84f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(54.11f)
                arcToRelative(4f, 4f, 0f, false, true, -3.86f, -2.95f)
                lineTo(28.34f, 128.7f)
                lineTo(68f, 69.21f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(121.75f, 1.05f)
                arcToRelative(4f, 4f, 0f, false, true, -3.86f, 2.95f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(188f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(69.21f)
                lineToRelative(39.66f, 59.49f)
                close()
            }
        }.build()
        return _Hoodie!!
    }

@Suppress("ObjectPropertyName")
private var _Hoodie: ImageVector? = null
