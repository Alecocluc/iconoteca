package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageStyleGuide20: ImageVector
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
                moveTo(9.65f, 11.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(5.38f, 5.3f)
                curveToRelative(-0.49f, 0.35f, -1.08f, 0.55f, -1.73f, 0.55f)
                horizontalLineTo(6f)
                curveToRelative(-0.65f, 0f, -1.24f, -0.2f, -1.73f, -0.55f)
                lineToRelative(5.38f, -5.3f)
                close()
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.65f, -0.2f, 1.25f, -0.56f, 1.74f)
                lineToRelative(-5.39f, -5.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 0f)
                lineToRelative(-5.4f, 5.3f)
                curveTo(3.22f, 15.25f, 3f, 14.65f, 3f, 14f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.23f, -1.37f)
                curveToRelative(1f, -0.1f, 1.87f, -0.8f, 2.15f, -1.84f)
                lineToRelative(1.03f, -3.86f)
                curveToRelative(0.09f, -0.31f, 0.1f, -0.63f, 0.07f, -0.93f)
                horizontalLineTo(14f)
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
                moveToRelative(7f, 3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveTo(4.19f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.8f, -0.95f)
                lineToRelative(2.9f, 0.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, 1.84f)
                lineTo(8.9f, 7.53f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 8.54f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.56f, -0.19f, -1.07f, -0.5f, -1.48f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 2f)
                horizontalLineTo(4.19f)
                close()
            }
        }.build()
        return _ImageStyleGuide20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageStyleGuide20: ImageVector? = null
