package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Toolbox28: ImageVector
    get() {
        if (_Toolbox28 != null) {
            return _Toolbox28!!
        }
        _Toolbox28 = ImageVector.Builder(
            name = "Toolbox28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(3.72f, 4f), end = Offset(4.28f, 7.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 8.5f)
                verticalLineTo(6.25f)
                curveTo(8f, 5f, 9f, 4f, 10.25f, 4f)
                horizontalLineToRelative(7.5f)
                curveTo(19f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(8.5f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.12f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(0.5f, 10.94f), end = Offset(2.4f, 33.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.25f, 24f)
                curveTo(3.01f, 24f, 2f, 22.99f, 2f, 21.75f)
                verticalLineTo(13.5f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(4.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(0.5f, 5.37f), end = Offset(1.12f, 22.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 10.25f)
                curveTo(2f, 9f, 3f, 8f, 4.25f, 8f)
                horizontalLineToRelative(19.5f)
                curveTo(25f, 8f, 26f, 9f, 26f, 10.25f)
                verticalLineTo(14f)
                horizontalLineTo(2f)
                verticalLineToRelative(-3.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEFEFEF), 1f to Color(0xFFDADADA), start = Offset(2.86f, 12f), end = Offset(3.64f, 16.78f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19.76f, 12f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.75f, -0.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEFEFEF), 1f to Color(0xFFDADADA), start = Offset(2.86f, 12f), end = Offset(3.64f, 16.78f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.26f, 12f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _Toolbox28!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox28: ImageVector? = null
