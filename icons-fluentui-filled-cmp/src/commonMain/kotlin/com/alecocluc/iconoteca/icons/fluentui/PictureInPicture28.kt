package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PictureInPicture28: ImageVector
    get() {
        if (_PictureInPicture28 != null) {
            return _PictureInPicture28!!
        }
        _PictureInPicture28 = ImageVector.Builder(
            name = "PictureInPicture28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.5f, 15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(8f)
                close()
                moveTo(22.25f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 26f, 6.75f)
                verticalLineToRelative(7.4f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1f, -0.15f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, 3.5f)
                verticalLineTo(23f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 19.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(16.5f)
                close()
            }
        }.build()
        return _PictureInPicture28!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPicture28: ImageVector? = null
