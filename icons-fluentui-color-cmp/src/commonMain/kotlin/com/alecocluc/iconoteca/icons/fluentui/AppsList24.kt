package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AppsList24: ImageVector
    get() {
        if (_AppsList24 != null) {
            return _AppsList24!!
        }
        _AppsList24 = ImageVector.Builder(
            name = "AppsList24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(7.05f, 1.71f), end = Offset(20.7f, 20f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(7.05f, 1.71f), end = Offset(20.7f, 20f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(7.05f, 1.71f), end = Offset(20.7f, 20f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(3.43f, 4.66f), end = Offset(6.48f, 20.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.25f, 16f)
                curveTo(7.2f, 16f, 8f, 16.8f, 8f, 17.75f)
                verticalLineToRelative(2.5f)
                curveTo(8f, 21.22f, 7.2f, 22f, 6.25f, 22f)
                horizontalLineToRelative(-2.5f)
                curveTo(2.78f, 22f, 2f, 21.22f, 2f, 20.25f)
                verticalLineToRelative(-2.5f)
                curveTo(2f, 16.8f, 2.78f, 16f, 3.75f, 16f)
                horizontalLineToRelative(2.5f)
                close()
                moveToRelative(0f, -7f)
                curveTo(7.2f, 9f, 8f, 9.78f, 8f, 10.75f)
                verticalLineToRelative(2.5f)
                curveTo(8f, 14.22f, 7.2f, 15f, 6.25f, 15f)
                horizontalLineToRelative(-2.5f)
                curveTo(2.78f, 15f, 2f, 14.22f, 2f, 13.25f)
                verticalLineToRelative(-2.5f)
                curveTo(2f, 9.78f, 2.78f, 9f, 3.75f, 9f)
                horizontalLineToRelative(2.5f)
                close()
                moveToRelative(0f, -7f)
                curveTo(7.2f, 2f, 8f, 2.78f, 8f, 3.75f)
                verticalLineToRelative(2.5f)
                curveTo(8f, 7.2f, 7.2f, 8f, 6.25f, 8f)
                horizontalLineToRelative(-2.5f)
                curveTo(2.78f, 8f, 2f, 7.2f, 2f, 6.25f)
                verticalLineToRelative(-2.5f)
                curveTo(2f, 2.78f, 2.78f, 2f, 3.75f, 2f)
                horizontalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _AppsList24!!
    }

@Suppress("ObjectPropertyName")
private var _AppsList24: ImageVector? = null
