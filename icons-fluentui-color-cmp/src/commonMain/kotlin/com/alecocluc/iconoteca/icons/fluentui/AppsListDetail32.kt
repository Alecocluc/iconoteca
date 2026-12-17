package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AppsListDetail32: ImageVector
    get() {
        if (_AppsListDetail32 != null) {
            return _AppsListDetail32!!
        }
        _AppsListDetail32 = ImageVector.Builder(
            name = "AppsListDetail32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(11.6f, 3.29f), end = Offset(26.9f, 26.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(11.6f, 3.29f), end = Offset(26.9f, 26.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(11.6f, 3.29f), end = Offset(26.9f, 26.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(11.6f, 3.29f), end = Offset(26.9f, 26.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 23f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(4.14f, 7.92f), end = Offset(9.33f, 25.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(4.14f, 7.92f), end = Offset(9.33f, 25.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 18f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _AppsListDetail32!!
    }

@Suppress("ObjectPropertyName")
private var _AppsListDetail32: ImageVector? = null
