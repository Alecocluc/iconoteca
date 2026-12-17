package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Hoodie: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 128f)
                lineToRelative(-22.39f, 82.1f)
                arcToRelative(8f, 8f, 0f, false, true, -7.72f, 5.9f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(184f)
                horizontalLineTo(88f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(54.11f)
                arcToRelative(8f, 8f, 0f, false, true, -7.72f, -5.9f)
                lineTo(24f, 128f)
                lineTo(72f, 56f)
                lineToRelative(56f, 32f)
                lineToRelative(56f, -32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238.66f, 123.56f)
                lineToRelative(-56.3f, -84.44f)
                arcTo(16f, 16f, 0f, false, false, 169.05f, 32f)
                horizontalLineTo(87f)
                arcToRelative(16f, 16f, 0f, false, false, -13.31f, 7.12f)
                lineToRelative(-56.3f, 84.44f)
                arcToRelative(8f, 8f, 0f, false, false, -1.06f, 6.54f)
                lineToRelative(22.39f, 82.11f)
                arcTo(16.05f, 16.05f, 0f, false, false, 54.11f, 224f)
                horizontalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(192f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(25.89f)
                arcToRelative(16.05f, 16.05f, 0f, false, false, 15.44f, -11.79f)
                lineToRelative(22.39f, -82.11f)
                arcTo(8f, 8f, 0f, false, false, 238.66f, 123.56f)
                close()
                moveTo(80f, 176f)
                verticalLineTo(69.79f)
                lineTo(104f, 83.5f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(92.64f)
                lineTo(124f, 95f)
                arcTo(8f, 8f, 0f, false, false, 132f, 95f)
                lineToRelative(4f, -2.31f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(83.5f)
                lineToRelative(24f, -13.71f)
                verticalLineTo(176f)
                close()
                moveTo(169.05f, 48f)
                lineToRelative(3.54f, 5.31f)
                lineTo(128f, 78.79f)
                lineTo(83.41f, 53.31f)
                lineTo(87f, 48f)
                close()
                moveTo(80f, 208f)
                horizontalLineTo(54.11f)
                lineTo(32.68f, 129.41f)
                lineTo(64f, 82.42f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                close()
                moveToRelative(121.89f, 0f)
                horizontalLineTo(176f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(82.42f)
                lineToRelative(31.32f, 47f)
                close()
            }
        }.build()
        return _Hoodie!!
    }

@Suppress("ObjectPropertyName")
private var _Hoodie: ImageVector? = null
