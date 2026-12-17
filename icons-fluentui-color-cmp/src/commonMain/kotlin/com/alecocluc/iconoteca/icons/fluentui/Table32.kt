package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Table32: ImageVector
    get() {
        if (_Table32 != null) {
            return _Table32!!
        }
        _Table32 = ImageVector.Builder(
            name = "Table32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF98F0B0), start = Offset(4.86f, 4.86f), end = Offset(27.14f, 27.14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 3f)
                horizontalLineToRelative(14f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(14f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineToRelative(-14f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineToRelative(-14f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF1A7F7C), start = Offset(3f, 3f), end = Offset(29f, 29f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 29f)
                horizontalLineToRelative(2.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(22f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(0f, -9f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(-2f, -8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(2f, -2f)
                horizontalLineToRelative(7f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineTo(22f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(-2f, -7f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-8f)
                verticalLineTo(3f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(0f, 19f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-10f, -2f)
                verticalLineToRelative(-8f)
                horizontalLineTo(3f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(0f, -10f)
                verticalLineTo(3f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(0f, 19f)
                verticalLineToRelative(-7f)
                horizontalLineTo(3f)
                verticalLineToRelative(2.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _Table32!!
    }

@Suppress("ObjectPropertyName")
private var _Table32: ImageVector? = null
