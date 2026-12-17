package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PictureInPictureExit20: ImageVector
    get() {
        if (_PictureInPictureExit20 != null) {
            return _PictureInPictureExit20!!
        }
        _PictureInPictureExit20 = ImageVector.Builder(
            name = "PictureInPictureExit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveTo(10f, 2.67f, 9.33f, 2f, 8.5f, 2f)
                horizontalLineToRelative(-6f)
                curveTo(1.67f, 2f, 1f, 2.67f, 1f, 3.5f)
                verticalLineToRelative(4f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2.5f, 9f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.17f, 0f, -0.34f, -0.02f, -0.5f, -0.05f)
                verticalLineToRelative(4.3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 17f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18f, 14.25f)
                verticalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.25f, 5f)
                horizontalLineTo(11f)
                verticalLineToRelative(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.5f, 10f)
                close()
                moveToRelative(3.85f, 0.65f)
                lineTo(15f, 13.29f)
                verticalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.8f)
                lineToRelative(-2.65f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                close()
            }
        }.build()
        return _PictureInPictureExit20!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureExit20: ImageVector? = null
