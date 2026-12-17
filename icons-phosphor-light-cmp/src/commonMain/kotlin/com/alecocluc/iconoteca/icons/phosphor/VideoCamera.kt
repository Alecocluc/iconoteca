package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.VideoCamera: ImageVector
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
                moveTo(250.83f, 74.71f)
                arcToRelative(6f, 6f, 0f, false, false, -6.16f, 0.3f)
                lineTo(206f, 100.79f)
                verticalLineTo(72f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 72f)
                verticalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(155.21f)
                lineTo(244.67f, 181f)
                arcToRelative(6f, 6f, 0f, false, false, 9.33f, -5f)
                verticalLineTo(80f)
                arcTo(6f, 6f, 0f, false, false, 250.83f, 74.71f)
                close()
                moveTo(194f, 184f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(48f, -19.21f)
                lineToRelative(-36f, -24f)
                verticalLineTo(115.21f)
                lineToRelative(36f, -24f)
                close()
            }
        }.build()
        return _VideoCamera!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCamera: ImageVector? = null
