package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageStyleGuide20: ImageVector
    get() {
        if (_ImageStyleGuide20 != null) {
            return _ImageStyleGuide20!!
        }
        _ImageStyleGuide20 = ImageVector.Builder(
            name = "ImageStyleGuide20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.37f, 0.1f, 0.72f, 0.28f, 1.02f)
                lineToRelative(4.67f, -4.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.1f, 0f)
                lineToRelative(4.67f, 4.6f)
                arcTo(2f, 2f, 0f, false, false, 16f, 14f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-3.1f)
                lineToRelative(0.01f, -0.07f)
                curveToRelative(0.09f, -0.31f, 0.1f, -0.63f, 0.07f, -0.93f)
                horizontalLineTo(14f)
                close()
                moveToRelative(-3.65f, 8.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-4.66f, 4.58f)
                arcTo(2f, 2f, 0f, false, false, 6f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.01f, -0.27f)
                lineToRelative(-4.66f, -4.58f)
                close()
                moveTo(5.5f, 3f)
                curveTo(6.33f, 3f, 7f, 3.67f, 7f, 4.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 8.5f)
                verticalLineToRelative(-4f)
                curveTo(1f, 3.67f, 1.67f, 3f, 2.5f, 3f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(7f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveTo(4.19f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.8f, -0.95f)
                lineToRelative(2.9f, 0.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, 1.84f)
                lineTo(8.9f, 7.53f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 8.54f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 2f)
                horizontalLineTo(4.19f)
                close()
                moveToRelative(8.31f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
            }
        }.build()
        return _ImageStyleGuide20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageStyleGuide20: ImageVector? = null
