package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Table28: ImageVector
    get() {
        if (_Table28 != null) {
            return _Table28!!
        }
        _Table28 = ImageVector.Builder(
            name = "Table28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB0F098), 1f to Color(0xFF98F0B0), start = Offset(4.57f, 4.57f), end = Offset(23.43f, 23.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 3f)
                horizontalLineToRelative(12f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(12f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                horizontalLineToRelative(-12f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineToRelative(-12f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF1A7F7C), start = Offset(3f, 3f), end = Offset(25f, 25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(3f)
                verticalLineTo(6.75f)
                close()
                moveTo(3f, 11f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, 7.5f)
                verticalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(8f, 6.5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6.5f)
                horizontalLineToRelative(-6f)
                verticalLineTo(25f)
                close()
                moveToRelative(7.5f, 0f)
                horizontalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(-6.5f)
                verticalLineTo(25f)
                close()
                moveToRelative(6.5f, -8f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(25f)
                close()
                moveToRelative(0f, -7.5f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(25f)
                close()
                moveTo(17f, 3f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                close()
                moveToRelative(0f, 8f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _Table28!!
    }

@Suppress("ObjectPropertyName")
private var _Table28: ImageVector? = null
