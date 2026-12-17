package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CodePyRectangle16: ImageVector
    get() {
        if (_CodePyRectangle16 != null) {
            return _CodePyRectangle16!!
        }
        _CodePyRectangle16 = ImageVector.Builder(
            name = "CodePyRectangle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 6f)
                horizontalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                close()
                moveTo(5f, 8f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(5f, 0.67f)
                lineToRelative(1.4f, -1.87f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.8f, -0.6f)
                lineTo(9.5f, 7.67f)
                lineTo(8.4f, 6.2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.8f, 0.6f)
                lineTo(9f, 8.67f)
                verticalLineToRelative(1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(8.67f)
                close()
                moveTo(2.75f, 3f)
                curveTo(1.78f, 3f, 1f, 3.78f, 1f, 4.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveTo(14f, 3.78f, 13.22f, 3f, 12.25f, 3f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(2f, 4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _CodePyRectangle16!!
    }

@Suppress("ObjectPropertyName")
private var _CodePyRectangle16: ImageVector? = null
