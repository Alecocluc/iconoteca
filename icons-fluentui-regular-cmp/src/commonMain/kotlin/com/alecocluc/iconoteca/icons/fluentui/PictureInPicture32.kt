package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PictureInPicture32: ImageVector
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
                moveTo(28f, 17f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-9f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(9f)
                close()
                moveTo(25.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 7.5f)
                verticalLineToRelative(8.47f)
                curveToRelative(-0.6f, -0.3f, -1.28f, -0.47f, -2f, -0.47f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 25f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-8f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 3f)
                horizontalLineToRelative(19f)
                close()
            }
        }.build()
        return _PictureInPicture32!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPicture32: ImageVector? = null
