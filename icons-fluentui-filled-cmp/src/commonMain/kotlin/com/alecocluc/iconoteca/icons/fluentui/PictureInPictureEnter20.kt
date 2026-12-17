package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PictureInPictureEnter20: ImageVector
    get() {
        if (_PictureInPictureEnter20 != null) {
            return _PictureInPictureEnter20!!
        }
        _PictureInPictureEnter20 = ImageVector.Builder(
            name = "PictureInPictureEnter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 5.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 15f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.17f, 0f, 0.34f, 0.02f, 0.5f, 0.05f)
                verticalLineToRelative(-4.3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.25f, 3f)
                horizontalLineTo(4.75f)
                close()
                moveToRelative(0.6f, 2.65f)
                lineTo(8f, 8.29f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.8f)
                lineTo(4.64f, 6.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                close()
                moveTo(18f, 11.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.5f, -0.09f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                close()
            }
        }.build()
        return _PictureInPictureEnter20!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureEnter20: ImageVector? = null
