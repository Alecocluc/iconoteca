package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Toolbox20: ImageVector
    get() {
        if (_Toolbox20 != null) {
            return _Toolbox20!!
        }
        _Toolbox20 = ImageVector.Builder(
            name = "Toolbox20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(3.14f, 3f), end = Offset(3.97f, 6.84f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 4.75f)
                curveTo(6f, 3.78f, 6.78f, 3f, 7.75f, 3f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(4.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineTo(7.5f)
                horizontalLineTo(6f)
                verticalLineTo(4.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.12f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(1f, 6.69f), end = Offset(2.78f, 24.31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 17f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9.5f)
                horizontalLineTo(2f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(1f, 4.5f), end = Offset(1.3f, 14.08f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEFEFEF), 1f to Color(0xFFDADADA), start = Offset(3.14f, 9f), end = Offset(3.52f, 11.62f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.75f, 9f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEFEFEF), 1f to Color(0xFFDADADA), start = Offset(3.14f, 9f), end = Offset(3.52f, 11.62f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.25f, 9f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _Toolbox20!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox20: ImageVector? = null
