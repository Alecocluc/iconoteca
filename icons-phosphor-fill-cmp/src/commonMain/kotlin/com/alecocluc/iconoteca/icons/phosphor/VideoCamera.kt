package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.VideoCamera: ImageVector
    get() {
        if (_VideoCamera != null) {
            return _VideoCamera!!
        }
        _VideoCamera = ImageVector.Builder(
            name = "VideoCamera",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 72f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 32f, 56f)
                horizontalLineTo(176f)
                arcTo(16f, 16f, 0f, false, true, 192f, 72f)
                close()
                moveToRelative(58f, 0.25f)
                arcToRelative(8.23f, 8.23f, 0f, false, false, -6.63f, 1.22f)
                lineTo(209.78f, 95.86f)
                arcTo(4f, 4f, 0f, false, false, 208f, 99.19f)
                verticalLineToRelative(57.62f)
                arcToRelative(4f, 4f, 0f, false, false, 1.78f, 3.33f)
                lineToRelative(33.78f, 22.52f)
                arcToRelative(8f, 8f, 0f, false, false, 8.58f, 0.19f)
                arcToRelative(8.33f, 8.33f, 0f, false, false, 3.86f, -7.17f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 250f, 72.25f)
                close()
            }
        }.build()
        return _VideoCamera!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCamera: ImageVector? = null
