package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ListBar32: ImageVector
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
                moveTo(12f, 28f)
                horizontalLineToRelative(13.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(0f, -9f)
                horizontalLineToRelative(13.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(-2f, -6f)
                verticalLineToRelative(6f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 16.5f)
                verticalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 13f)
                horizontalLineTo(10f)
                close()
                moveToRelative(2f, -2f)
                horizontalLineToRelative(13.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 28f, 8.5f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 4f)
                horizontalLineTo(12f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(-2f, -7f)
                verticalLineToRelative(7f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 8.5f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineTo(10f)
                close()
                moveToRelative(0f, 17f)
                verticalLineToRelative(7f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 25.5f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 21f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _ListBar32!!
    }

@Suppress("ObjectPropertyName")
private var _ListBar32: ImageVector? = null
