package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.VideoCamera: ImageVector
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
                moveTo(249.45f, 69.31f)
                arcToRelative(12f, 12f, 0f, false, false, -12.51f, 1f)
                lineTo(212f, 88.43f)
                verticalLineTo(72f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 72f)
                verticalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(167.57f)
                lineToRelative(24.94f, 18.14f)
                arcTo(12f, 12f, 0f, false, false, 256f, 176f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 249.45f, 69.31f)
                close()
                moveTo(188f, 180f)
                horizontalLineTo(36f)
                verticalLineTo(76f)
                horizontalLineTo(188f)
                close()
                moveToRelative(44f, -27.57f)
                lineToRelative(-20f, -14.54f)
                verticalLineTo(118.11f)
                lineToRelative(20f, -14.54f)
                close()
            }
        }.build()
        return _VideoCamera!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCamera: ImageVector? = null
