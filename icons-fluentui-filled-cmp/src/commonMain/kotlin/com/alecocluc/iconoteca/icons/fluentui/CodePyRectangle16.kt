package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodePyRectangle16: ImageVector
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
                moveTo(5.5f, 7f)
                horizontalLineTo(5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(6.75f, -4f)
                horizontalLineToRelative(-9.5f)
                curveTo(1.78f, 3f, 1f, 3.79f, 1f, 4.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.96f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.96f, 0f, 1.75f, -0.79f, 1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveTo(14f, 3.79f, 13.21f, 3f, 12.25f, 3f)
                close()
                moveTo(6.56f, 8.56f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.5f, 9f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, 2.56f)
                close()
                moveTo(11.4f, 6.8f)
                lineTo(10f, 8.67f)
                verticalLineToRelative(1.83f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(8.67f)
                lineTo(7.6f, 6.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, -0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.33f, 0.2f)
                lineToRelative(1.1f, 1.47f)
                lineToRelative(1.1f, -1.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.1f, 0.7f)
                close()
            }
        }.build()
        return _CodePyRectangle16!!
    }

@Suppress("ObjectPropertyName")
private var _CodePyRectangle16: ImageVector? = null
