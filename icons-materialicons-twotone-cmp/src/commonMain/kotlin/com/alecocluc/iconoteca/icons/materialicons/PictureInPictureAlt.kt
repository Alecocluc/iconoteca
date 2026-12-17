package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PictureInPictureAlt: ImageVector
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
                moveToRelative(-2f, 4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(4f, -12f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.88f, -2f, 1.98f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4.98f)
                curveTo(23f, 3.88f, 22.1f, 3f, 21f, 3f)
                close()
                moveToRelative(0f, 16.02f)
                horizontalLineTo(3f)
                verticalLineTo(4.97f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(14.05f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13f, 13f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _PictureInPictureAlt!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureAlt: ImageVector? = null
