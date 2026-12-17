package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PhotoAlbum: ImageVector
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
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(16f)
                verticalLineTo(2f)
                close()
                moveToRelative(-9f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(7f)
                lineToRelative(-2.5f, -1.5f)
                lineTo(11f, 11f)
                verticalLineTo(4f)
                close()
                moveTo(7f, 18f)
                lineToRelative(2.38f, -3.17f)
                lineTo(11f, 17f)
                lineToRelative(2.62f, -3.5f)
                lineTo(17f, 18f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _PhotoAlbum!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoAlbum: ImageVector? = null
