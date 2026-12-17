package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GooglePhotosLogo: ImageVector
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
                moveTo(232f, 124f)
                horizontalLineTo(185.68f)
                arcTo(68f, 68f, 0f, false, false, 128f, 20f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(70.32f)
                arcTo(68f, 68f, 0f, false, false, 20f, 128f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(70.32f)
                arcTo(68f, 68f, 0f, false, false, 128f, 236f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(185.68f)
                arcTo(68f, 68f, 0f, false, false, 236f, 128f)
                arcTo(4f, 4f, 0f, false, false, 232f, 124f)
                close()
                moveTo(188f, 88f)
                arcToRelative(59.28f, 59.28f, 0f, false, true, -12f, 36f)
                horizontalLineTo(132f)
                verticalLineTo(28.13f)
                arcTo(60.08f, 60.08f, 0f, false, true, 188f, 88f)
                close()
                moveTo(88f, 68f)
                arcToRelative(59.28f, 59.28f, 0f, false, true, 36f, 12f)
                verticalLineToRelative(44f)
                horizontalLineTo(28.13f)
                arcTo(60.08f, 60.08f, 0f, false, true, 88f, 68f)
                close()
                moveTo(68f, 168f)
                arcToRelative(59.28f, 59.28f, 0f, false, true, 12f, -36f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(95.87f)
                arcTo(60.08f, 60.08f, 0f, false, true, 68f, 168f)
                close()
                moveToRelative(100f, 20f)
                arcToRelative(59.28f, 59.28f, 0f, false, true, -36f, -12f)
                verticalLineTo(132f)
                horizontalLineToRelative(95.87f)
                arcTo(60.08f, 60.08f, 0f, false, true, 168f, 188f)
                close()
            }
        }.build()
        return _GooglePhotosLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePhotosLogo: ImageVector? = null
