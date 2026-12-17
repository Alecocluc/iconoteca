package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.VideoCamera: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 72f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(192f)
                arcTo(8f, 8f, 0f, false, true, 200f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251.77f, 73f)
                arcToRelative(8f, 8f, 0f, false, false, -8.21f, 0.39f)
                lineTo(208f, 97.05f)
                verticalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 72f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(159f)
                lineToRelative(35.56f, 23.71f)
                arcTo(8f, 8f, 0f, false, false, 248f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 251.77f, 73f)
                close()
                moveTo(192f, 184f)
                horizontalLineTo(32f)
                verticalLineTo(72f)
                horizontalLineTo(192f)
                verticalLineTo(184f)
                close()
                moveToRelative(48f, -22.95f)
                lineToRelative(-32f, -21.33f)
                verticalLineTo(116.28f)
                lineTo(240f, 95f)
                close()
            }
        }.build()
        return _VideoCamera!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCamera: ImageVector? = null
