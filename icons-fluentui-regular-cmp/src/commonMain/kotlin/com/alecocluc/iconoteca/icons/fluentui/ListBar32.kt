package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ListBar32: ImageVector
    get() {
        if (_ListBar32 != null) {
            return _ListBar32!!
        }
        _ListBar32 = ImageVector.Builder(
            name = "ListBar32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 4f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.98f, 0.4f, 1.86f, 1.05f, 2.5f)
                arcTo(3.49f, 3.49f, 0f, false, false, 4f, 14.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.98f, 0.4f, 1.86f, 1.05f, 2.5f)
                arcTo(3.49f, 3.49f, 0f, false, false, 4f, 22.5f)
                verticalLineToRelative(2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                horizontalLineToRelative(17f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.98f, -0.4f, -1.86f, -1.05f, -2.5f)
                arcTo(3.49f, 3.49f, 0f, false, false, 28f, 17.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.98f, -0.4f, -1.86f, -1.05f, -2.5f)
                arcTo(3.49f, 3.49f, 0f, false, false, 28f, 9.5f)
                verticalLineToRelative(-2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(6f, 22.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(5f)
                horizontalLineTo(7.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 24.5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(6f, 3.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(12f)
                close()
                moveToRelative(0f, -7f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(12f)
                close()
                moveToRelative(0f, -8f)
                verticalLineTo(6f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(12f)
                close()
                moveToRelative(-2f, -5f)
                verticalLineToRelative(5f)
                horizontalLineTo(7.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 9.5f)
                verticalLineToRelative(-2f)
                curveTo(6f, 6.67f, 6.67f, 6f, 7.5f, 6f)
                horizontalLineTo(10f)
                close()
                moveToRelative(0f, 7f)
                verticalLineToRelative(6f)
                horizontalLineTo(7.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 17.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _ListBar32!!
    }

@Suppress("ObjectPropertyName")
private var _ListBar32: ImageVector? = null
