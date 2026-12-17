package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageAltText16: ImageVector
    get() {
        if (_ImageAltText16 != null) {
            return _ImageAltText16!!
        }
        _ImageAltText16 = ImageVector.Builder(
            name = "ImageAltText16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                close()
                moveToRelative(5.5f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(-3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(3f, 12.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(3f)
                horizontalLineToRelative(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.5f, -0.15f, 0.98f, -0.41f, 1.38f)
                lineTo(10.2f, 9.49f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -2.4f, 0f)
                lineTo(3.4f, 13.88f)
                curveTo(3.15f, 13.48f, 3f, 13f, 3f, 12.5f)
                close()
                moveToRelative(9.5f, -6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(1.38f, 8.09f)
                lineTo(9.5f, 10.2f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -1f, 0f)
                lineTo(4.13f, 14.6f)
                curveToRelative(0.4f, 0.26f, 0.87f, 0.41f, 1.38f, 0.41f)
                horizontalLineToRelative(7f)
                curveToRelative(0.5f, 0f, 0.98f, -0.15f, 1.38f, -0.41f)
                close()
            }
        }.build()
        return _ImageAltText16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageAltText16: ImageVector? = null
