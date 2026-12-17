package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PhotoAlbum: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(16f, 4f)
                verticalLineToRelative(7f)
                lineToRelative(-2.5f, -1.5f)
                lineTo(11f, 11f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(12f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(7f, 18f)
                lineToRelative(2.38f, -3.17f)
                lineTo(11f, 17f)
                lineToRelative(2.62f, -3.5f)
                lineTo(17f, 18f)
                horizontalLineTo(7f)
                close()
            }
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
                moveToRelative(0f, 18f)
                horizontalLineTo(6f)
                verticalLineTo(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(7f)
                lineToRelative(2.5f, -1.5f)
                lineTo(16f, 11f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(-4.38f, -6.5f)
                lineTo(17f, 18f)
                horizontalLineTo(7f)
                lineToRelative(2.38f, -3.17f)
                lineTo(11f, 17f)
                lineToRelative(2.62f, -3.5f)
                close()
            }
        }.build()
        return _PhotoAlbum!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoAlbum: ImageVector? = null
