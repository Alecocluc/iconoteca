package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GooglePhotosLogo: ImageVector
    get() {
        if (_GooglePhotosLogo != null) {
            return _GooglePhotosLogo!!
        }
        _GooglePhotosLogo = ImageVector.Builder(
            name = "GooglePhotosLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 120f)
                horizontalLineTo(192.49f)
                arcTo(72f, 72f, 0f, false, false, 128f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(63.51f)
                arcTo(72f, 72f, 0f, false, false, 16f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(63.51f)
                arcTo(72f, 72f, 0f, false, false, 128f, 240f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(192.49f)
                arcTo(72f, 72f, 0f, false, false, 240f, 128f)
                arcTo(8f, 8f, 0f, false, false, 232f, 120f)
                close()
                moveTo(88f, 72f)
                arcToRelative(55.31f, 55.31f, 0f, false, true, 32f, 10f)
                verticalLineToRelative(38f)
                horizontalLineTo(32.57f)
                arcTo(56.09f, 56.09f, 0f, false, true, 88f, 72f)
                close()
                moveToRelative(80f, 112f)
                arcTo(55.31f, 55.31f, 0f, false, true, 136f, 174f)
                verticalLineTo(136f)
                horizontalLineToRelative(87.43f)
                arcTo(56.09f, 56.09f, 0f, false, true, 168f, 184f)
                close()
            }
        }.build()
        return _GooglePhotosLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePhotosLogo: ImageVector? = null
