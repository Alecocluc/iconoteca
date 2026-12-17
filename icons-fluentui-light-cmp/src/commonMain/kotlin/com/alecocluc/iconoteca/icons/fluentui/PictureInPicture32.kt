package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PictureInPicture32: ImageVector
    get() {
        if (_PictureInPicture32 != null) {
            return _PictureInPicture32!!
        }
        _PictureInPicture32 = ImageVector.Builder(
            name = "PictureInPicture32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 27f)
                horizontalLineToRelative(8.23f)
                curveToRelative(-0.1f, -0.32f, -0.17f, -0.66f, -0.2f, -1f)
                horizontalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 22.5f)
                verticalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(19f)
                arcTo(3.5f, 3.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(8.23f)
                curveToRelative(0.35f, 0.1f, 0.69f, 0.26f, 1f, 0.44f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 3f)
                horizontalLineToRelative(-19f)
                close()
                moveTo(16f, 20.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, -3.5f)
                horizontalLineToRelative(8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, -3.5f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _PictureInPicture32!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPicture32: ImageVector? = null
