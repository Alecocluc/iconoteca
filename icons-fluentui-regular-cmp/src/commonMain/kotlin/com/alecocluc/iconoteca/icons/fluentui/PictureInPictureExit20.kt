package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PictureInPictureExit20: ImageVector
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
                curveToRelative(0f, 0.65f, 0.42f, 1.2f, 1f, 1.41f)
                lineToRelative(0.02f, 0.01f)
                curveToRelative(0.15f, 0.05f, 0.31f, 0.08f, 0.48f, 0.08f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(6.75f, -3f)
                horizontalLineTo(11f)
                verticalLineTo(5f)
                horizontalLineToRelative(4.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 7.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15.25f, 17f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 14.25f)
                verticalLineToRelative(-4.3f)
                curveToRelative(0.16f, 0.03f, 0.33f, 0.05f, 0.5f, 0.05f)
                horizontalLineTo(3f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-6.5f)
                curveTo(17f, 6.78f, 16.22f, 6f, 15.25f, 6f)
                close()
                moveTo(14f, 12.3f)
                lineToRelative(-2.65f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(13.29f, 13f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1.8f)
                close()
            }
        }.build()
        return _PictureInPictureExit20!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureExit20: ImageVector? = null
