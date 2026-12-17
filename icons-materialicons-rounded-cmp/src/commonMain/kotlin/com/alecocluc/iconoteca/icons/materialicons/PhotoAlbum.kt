package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PhotoAlbum: ImageVector
    get() {
        if (_PhotoAlbum != null) {
            return _PhotoAlbum!!
        }
        _PhotoAlbum = ImageVector.Builder(
            name = "PhotoAlbum",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-2.76f, 8.55f)
                lineTo(13.5f, 9.5f)
                lineToRelative(-1.74f, 1.05f)
                curveToRelative(-0.33f, 0.2f, -0.76f, -0.04f, -0.76f, -0.43f)
                verticalLineTo(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(6.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.43f)
                close()
                moveTo(7.6f, 17.2f)
                lineToRelative(1.38f, -1.83f)
                curveToRelative(0.2f, -0.27f, 0.6f, -0.27f, 0.8f, 0f)
                lineTo(11f, 17f)
                lineToRelative(2.23f, -2.97f)
                curveToRelative(0.2f, -0.27f, 0.6f, -0.27f, 0.8f, 0f)
                lineToRelative(2.38f, 3.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.8f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.8f)
                close()
            }
        }.build()
        return _PhotoAlbum!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoAlbum: ImageVector? = null
