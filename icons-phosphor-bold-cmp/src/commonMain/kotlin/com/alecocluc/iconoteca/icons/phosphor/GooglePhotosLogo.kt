package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GooglePhotosLogo: ImageVector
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
                moveTo(232f, 116f)
                horizontalLineTo(198.64f)
                arcTo(76f, 76f, 0f, false, false, 128f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(57.36f)
                arcTo(76f, 76f, 0f, false, false, 12f, 128f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(57.36f)
                arcTo(76f, 76f, 0f, false, false, 128f, 244f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(198.64f)
                arcTo(76f, 76f, 0f, false, false, 244f, 128f)
                arcTo(12f, 12f, 0f, false, false, 232f, 116f)
                close()
                moveTo(180f, 88f)
                arcToRelative(51.38f, 51.38f, 0f, false, true, -8.18f, 28f)
                horizontalLineTo(140f)
                verticalLineTo(37.4f)
                arcTo(52.09f, 52.09f, 0f, false, true, 180f, 88f)
                close()
                moveTo(88f, 76f)
                arcToRelative(51.38f, 51.38f, 0f, false, true, 28f, 8.18f)
                verticalLineTo(116f)
                horizontalLineTo(37.4f)
                arcTo(52.09f, 52.09f, 0f, false, true, 88f, 76f)
                close()
                moveTo(76f, 168f)
                arcToRelative(51.38f, 51.38f, 0f, false, true, 8.18f, -28f)
                horizontalLineTo(116f)
                verticalLineToRelative(78.6f)
                arcTo(52.09f, 52.09f, 0f, false, true, 76f, 168f)
                close()
                moveToRelative(92f, 12f)
                arcToRelative(51.38f, 51.38f, 0f, false, true, -28f, -8.18f)
                verticalLineTo(140f)
                horizontalLineToRelative(78.6f)
                arcTo(52.09f, 52.09f, 0f, false, true, 168f, 180f)
                close()
            }
        }.build()
        return _GooglePhotosLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePhotosLogo: ImageVector? = null
