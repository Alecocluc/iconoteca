package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageStyleGuide16: ImageVector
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
                moveTo(12.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 12.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.23f, 0.05f, 0.45f, 0.15f, 0.65f)
                lineTo(7.8f, 9.5f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(3.65f, 3.65f)
                curveToRelative(0.1f, -0.2f, 0.15f, -0.42f, 0.15f, -0.65f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1.88f)
                lineToRelative(0.27f, -1f)
                horizontalLineToRelative(1.61f)
                close()
                moveToRelative(-3f, 7.2f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -1f, 0f)
                lineToRelative(-3.65f, 3.65f)
                curveToRelative(0.2f, 0.1f, 0.42f, 0.15f, 0.65f, 0.15f)
                horizontalLineToRelative(7f)
                curveToRelative(0.23f, 0f, 0.45f, -0.05f, 0.65f, -0.15f)
                lineTo(9.5f, 10.2f)
                close()
                moveTo(5.5f, 2f)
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
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.8f, -0.95f)
                lineToRelative(2.9f, 0.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, 1.84f)
                lineTo(8.9f, 6.53f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 7.54f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 1f)
                horizontalLineTo(4.19f)
                close()
                moveToRelative(7.3f, 4.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _ImageStyleGuide16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageStyleGuide16: ImageVector? = null
