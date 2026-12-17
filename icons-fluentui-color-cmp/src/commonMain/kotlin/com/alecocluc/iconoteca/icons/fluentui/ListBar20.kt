package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ListBar20: ImageVector
    get() {
        if (_ListBar20 != null) {
            return _ListBar20!!
        }
        _ListBar20 = ImageVector.Builder(
            name = "ListBar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(4.92f, 1f), end = Offset(16.95f, 16.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.5f, 7f)
                horizontalLineTo(7f)
                lineToRelative(-0.5f, -2f)
                lineTo(7f, 3f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(4.92f, 1f), end = Offset(16.95f, 16.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 12f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(7f)
                lineToRelative(-0.5f, 2f)
                lineToRelative(0.5f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(4.92f, 1f), end = Offset(16.95f, 16.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 17f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(7f)
                lineToRelative(-0.5f, 2f)
                lineToRelative(0.5f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(3.95f, 4.86f), end = Offset(9.94f, 7.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 7f)
                verticalLineTo(3f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(1f)
                curveTo(3f, 6.33f, 3.67f, 7f, 4.5f, 7f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(3.95f, 4.86f), end = Offset(9.94f, 7.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 8f)
                verticalLineToRelative(4f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineToRelative(-1f)
                curveTo(3f, 8.67f, 3.67f, 8f, 4.5f, 8f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(3.95f, 4.86f), end = Offset(9.94f, 7.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 13f)
                verticalLineToRelative(4f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _ListBar20!!
    }

@Suppress("ObjectPropertyName")
private var _ListBar20: ImageVector? = null
