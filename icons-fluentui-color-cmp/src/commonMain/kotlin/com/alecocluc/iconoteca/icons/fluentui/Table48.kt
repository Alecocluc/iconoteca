package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Table48: ImageVector
    get() {
        if (_Table48 != null) {
            return _Table48!!
        }
        _Table48 = ImageVector.Builder(
            name = "Table48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF98F0B0), start = Offset(8.57f, 8.57f), end = Offset(39.43f, 39.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 6f)
                horizontalLineToRelative(19f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 8.5f, 8.5f)
                verticalLineToRelative(19f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -8.5f, 8.5f)
                horizontalLineToRelative(-19f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -8.5f, -8.5f)
                verticalLineToRelative(-19f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 8.5f, -8.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF1A7F7C), start = Offset(6f, 6f), end = Offset(42f, 42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(4.25f)
                horizontalLineToRelative(10.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-4.25f)
                close()
                moveTo(19f, 6f)
                verticalLineToRelative(10.5f)
                horizontalLineToRelative(10f)
                verticalLineTo(6f)
                horizontalLineTo(19f)
                close()
                moveToRelative(-2.5f, 13f)
                horizontalLineTo(6f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(10.5f)
                verticalLineTo(19f)
                close()
                moveTo(19f, 29f)
                verticalLineTo(19f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(10f)
                horizontalLineTo(19f)
                close()
                moveToRelative(-2.5f, 2.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(4.25f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(4.25f)
                verticalLineTo(31.5f)
                close()
                moveTo(19f, 42f)
                horizontalLineToRelative(10f)
                verticalLineTo(31.5f)
                horizontalLineTo(19f)
                verticalLineTo(42f)
                close()
                moveToRelative(12.5f, 0f)
                verticalLineTo(31.5f)
                horizontalLineTo(42f)
                verticalLineToRelative(4.25f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineTo(31.5f)
                close()
                moveTo(42f, 19f)
                verticalLineToRelative(10f)
                horizontalLineTo(31.5f)
                verticalLineTo(19f)
                horizontalLineTo(42f)
                close()
                moveToRelative(0f, -2.5f)
                verticalLineToRelative(-4.25f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineTo(31.5f)
                verticalLineToRelative(10.5f)
                horizontalLineTo(42f)
                close()
            }
        }.build()
        return _Table48!!
    }

@Suppress("ObjectPropertyName")
private var _Table48: ImageVector? = null
