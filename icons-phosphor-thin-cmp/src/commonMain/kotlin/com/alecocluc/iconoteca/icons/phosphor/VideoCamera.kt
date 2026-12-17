package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.VideoCamera: ImageVector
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
                moveTo(249.89f, 76.47f)
                arcToRelative(4f, 4f, 0f, false, false, -4.11f, 0.2f)
                lineTo(204f, 104.53f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 72f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(151.47f)
                lineToRelative(41.78f, 27.86f)
                arcTo(4f, 4f, 0f, false, false, 252f, 176f)
                verticalLineTo(80f)
                arcTo(4f, 4f, 0f, false, false, 249.89f, 76.47f)
                close()
                moveTo(196f, 184f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(48f, -15.47f)
                lineToRelative(-40f, -26.67f)
                verticalLineTo(114.14f)
                lineToRelative(40f, -26.67f)
                close()
            }
        }.build()
        return _VideoCamera!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCamera: ImageVector? = null
