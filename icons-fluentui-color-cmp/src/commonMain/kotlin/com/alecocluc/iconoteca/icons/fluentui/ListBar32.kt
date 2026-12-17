package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ListBar32: ImageVector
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
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(7.3f, 0.57f), end = Offset(27.92f, 26.64f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 28f)
                horizontalLineToRelative(14.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineTo(11f)
                lineToRelative(-1f, 3.5f)
                lineToRelative(1f, 3.5f)
                close()
                moveToRelative(0f, -9f)
                horizontalLineToRelative(14.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineTo(11f)
                lineToRelative(-1f, 3f)
                lineToRelative(1f, 3f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineToRelative(14.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 28f, 8.5f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 4f)
                horizontalLineTo(11f)
                lineToRelative(-1f, 3.5f)
                lineToRelative(1f, 3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(5.66f, 7.19f), end = Offset(16.07f, 12.04f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 13f)
                verticalLineToRelative(6f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 16.5f)
                verticalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 13f)
                horizontalLineTo(11f)
                close()
                moveToRelative(0f, -9f)
                verticalLineToRelative(7f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 8.5f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineTo(11f)
                close()
                moveToRelative(0f, 17f)
                verticalLineToRelative(7f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 25.5f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 21f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _ListBar32!!
    }

@Suppress("ObjectPropertyName")
private var _ListBar32: ImageVector? = null
