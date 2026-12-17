package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Headphones28: ImageVector
    get() {
        if (_Headphones28 != null) {
            return _Headphones28!!
        }
        _Headphones28 = ImageVector.Builder(
            name = "Headphones28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(-5.5f, 4.2f), end = Offset(1.63f, 20.16f), tileMode = TileMode.Clamp),
            ) {
                moveTo(26f, 16f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                arcToRelative(10f, 10f, 0f, false, false, -20f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                verticalLineToRelative(-2f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(-6.57f, 2f), end = Offset(-3.91f, 13.9f), tileMode = TileMode.Clamp),
            ) {
                moveTo(26f, 16f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                arcToRelative(10f, 10f, 0f, false, false, -20f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                verticalLineToRelative(-2f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(3f, 16f), end = Offset(3f, 25.46f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 16f)
                verticalLineToRelative(9.46f)
                arcTo(4f, 4f, 0f, false, true, 2f, 22f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(3f, 16f), end = Offset(3f, 25.46f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 16f)
                verticalLineToRelative(9.46f)
                arcTo(4f, 4f, 0f, false, false, 26f, 22f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(20.63f, 16f), end = Offset(20.63f, 26f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 25.46f)
                verticalLineTo(16f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                curveToRelative(-0.73f, 0f, -1.41f, -0.2f, -2f, -0.54f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(20.63f, 16f), end = Offset(20.63f, 26f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 26f)
                curveToRelative(0.73f, 0f, 1.41f, -0.2f, 2f, -0.54f)
                verticalLineTo(16f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _Headphones28!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones28: ImageVector? = null
