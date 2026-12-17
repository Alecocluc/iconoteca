package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ListBarTreeOffset20: ImageVector
    get() {
        if (_ListBarTreeOffset20 != null) {
            return _ListBarTreeOffset20!!
        }
        _ListBarTreeOffset20 = ImageVector.Builder(
            name = "ListBarTreeOffset20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 7f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                close()
                moveTo(7f, 3f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(1f)
                curveTo(3f, 6.33f, 3.67f, 7f, 4.5f, 7f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                close()
                moveToRelative(3f, 9f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(4f)
                close()
                moveTo(9f, 8f)
                horizontalLineTo(6.5f)
                curveTo(5.67f, 8f, 5f, 8.67f, 5f, 9.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(9f)
                verticalLineTo(8f)
                close()
                moveToRelative(6.5f, 9f)
                horizontalLineTo(12f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveToRelative(-7f, -4f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                horizontalLineTo(8.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 15.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
            }
        }.build()
        return _ListBarTreeOffset20!!
    }

@Suppress("ObjectPropertyName")
private var _ListBarTreeOffset20: ImageVector? = null
