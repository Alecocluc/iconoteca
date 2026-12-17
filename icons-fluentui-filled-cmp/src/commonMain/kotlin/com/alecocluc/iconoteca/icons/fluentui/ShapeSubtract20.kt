package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShapeSubtract20: ImageVector
    get() {
        if (_ShapeSubtract20 != null) {
            return _ShapeSubtract20!!
        }
        _ShapeSubtract20 = ImageVector.Builder(
            name = "ShapeSubtract20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 13f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 18f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 7f)
                horizontalLineTo(13f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 2f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(8f, 9.5f)
                curveTo(8f, 8.67f, 8.67f, 8f, 9.5f, 8f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 15.5f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _ShapeSubtract20!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeSubtract20: ImageVector? = null
