package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageStyleGuide16: ImageVector
    get() {
        if (_ImageStyleGuide16 != null) {
            return _ImageStyleGuide16!!
        }
        _ImageStyleGuide16 = ImageVector.Builder(
            name = "ImageStyleGuide16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 10.2f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1f, 0f)
                lineToRelative(4.38f, 4.39f)
                curveToRelative(-0.4f, 0.26f, -0.87f, 0.41f, -1.38f, 0.41f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.5f, 0f, -0.98f, -0.15f, -1.38f, -0.41f)
                lineTo(8.5f, 10.2f)
                close()
                moveToRelative(4f, -7.2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.51f, -0.15f, 0.98f, -0.41f, 1.38f)
                lineTo(10.2f, 9.5f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -2.4f, 0f)
                lineTo(3.4f, 13.88f)
                curveTo(3.15f, 13.48f, 3f, 13f, 3f, 12.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.23f, -1.37f)
                curveToRelative(1f, -0.11f, 1.87f, -0.81f, 2.15f, -1.84f)
                lineTo(10.89f, 3f)
                horizontalLineToRelative(1.61f)
                close()
                moveToRelative(-7f, -1f)
                curveTo(6.33f, 2f, 7f, 2.67f, 7f, 3.5f)
                verticalLineToRelative(4f)
                curveTo(7f, 8.33f, 6.33f, 9f, 5.5f, 9f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 7.5f)
                verticalLineToRelative(-4f)
                curveTo(1f, 2.67f, 1.67f, 2f, 2.5f, 2f)
                horizontalLineToRelative(3f)
                close()
                moveTo(4.19f, 1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.8f, -0.94f)
                lineToRelative(2.9f, 0.77f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.05f, 1.84f)
                lineTo(8.91f, 6.53f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 7.54f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 1f)
                horizontalLineTo(4.19f)
                close()
                moveToRelative(7.3f, 4.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _ImageStyleGuide16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageStyleGuide16: ImageVector? = null
