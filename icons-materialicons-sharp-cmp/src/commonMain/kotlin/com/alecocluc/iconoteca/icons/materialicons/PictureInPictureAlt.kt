package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PictureInPictureAlt: ImageVector
    get() {
        if (_PictureInPictureAlt != null) {
            return _PictureInPictureAlt!!
        }
        _PictureInPictureAlt = ImageVector.Builder(
            name = "PictureInPictureAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 11f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(4f, 10f)
                verticalLineTo(3f)
                horizontalLineTo(1f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(22f)
                close()
                moveToRelative(-2f, -1.98f)
                horizontalLineTo(3f)
                verticalLineTo(4.97f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(14.05f)
                close()
            }
        }.build()
        return _PictureInPictureAlt!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureAlt: ImageVector? = null
