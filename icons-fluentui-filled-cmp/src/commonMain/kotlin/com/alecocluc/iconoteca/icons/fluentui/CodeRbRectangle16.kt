package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeRbRectangle16: ImageVector
    get() {
        if (_CodeRbRectangle16 != null) {
            return _CodeRbRectangle16!!
        }
        _CodeRbRectangle16 = ImageVector.Builder(
            name = "CodeRbRectangle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 7f)
                horizontalLineTo(5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(4.25f, 2f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                close()
                moveToRelative(0.1f, -1.15f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9.5f, 7f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                close()
                moveTo(12.25f, 3f)
                horizontalLineToRelative(-9.5f)
                curveTo(1.78f, 3f, 1f, 3.79f, 1f, 4.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.96f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.96f, 0f, 1.75f, -0.79f, 1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveTo(14f, 3.79f, 13.21f, 3f, 12.25f, 3f)
                close()
                moveToRelative(-5.03f, 7.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, 0.31f)
                curveToRelative(-0.47f, 0f, -0.59f, -0.46f, -0.7f, -0.9f)
                curveTo(5.96f, 9.74f, 5.78f, 9f, 5.5f, 9f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.02f, 2.59f)
                curveToRelative(0.24f, 0.4f, 0.4f, 0.82f, 0.5f, 1.27f)
                lineToRelative(0.07f, 0.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.12f, 0.54f)
                close()
                moveToRelative(3.94f, -0.67f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.41f, 0.98f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.23f, 2.36f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.43f, 1.66f)
                close()
            }
        }.build()
        return _CodeRbRectangle16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeRbRectangle16: ImageVector? = null
