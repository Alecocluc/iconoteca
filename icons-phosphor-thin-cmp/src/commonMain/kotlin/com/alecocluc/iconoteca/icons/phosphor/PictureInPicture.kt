package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PictureInPicture: ImageVector
    get() {
        if (_PictureInPicture != null) {
            return _PictureInPicture!!
        }
        _PictureInPicture = ImageVector.Builder(
            name = "PictureInPicture",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 52f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 64f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 216f, 52f)
                close()
                moveTo(36f, 192f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(60f)
                horizontalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(60f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 192f)
                close()
                moveToRelative(180f, 4f)
                horizontalLineTo(140f)
                verticalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(76f)
                verticalLineToRelative(60f)
                arcTo(4f, 4f, 0f, false, true, 216f, 196f)
                close()
            }
        }.build()
        return _PictureInPicture!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPicture: ImageVector? = null
