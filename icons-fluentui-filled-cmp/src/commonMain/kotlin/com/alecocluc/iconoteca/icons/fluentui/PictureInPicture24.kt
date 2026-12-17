package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PictureInPicture24: ImageVector
    get() {
        if (_PictureInPicture24 != null) {
            return _PictureInPicture24!!
        }
        _PictureInPicture24 = ImageVector.Builder(
            name = "PictureInPicture24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(9.5f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineTo(11f)
                verticalLineToRelative(-4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, 0.17f)
                verticalLineTo(6.25f)
                curveTo(22f, 4.45f, 20.54f, 3f, 18.75f, 3f)
                horizontalLineTo(5.25f)
                close()
                moveTo(22f, 13.27f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -0.27f)
                horizontalLineToRelative(-7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                close()
            }
        }.build()
        return _PictureInPicture24!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPicture24: ImageVector? = null
