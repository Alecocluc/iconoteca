package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Toolbox16: ImageVector
    get() {
        if (_Toolbox16 != null) {
            return _Toolbox16!!
        }
        _Toolbox16 = ImageVector.Builder(
            name = "Toolbox16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(2.86f, 3f), end = Offset(3.21f, 5.18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 5.5f)
                verticalLineToRelative(-1f)
                curveTo(5f, 3.67f, 5.69f, 3f, 6.5f, 3f)
                horizontalLineToRelative(3f)
                curveToRelative(0.84f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.12f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(1.25f, 5.44f), end = Offset(2.52f, 18.37f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(12f)
                verticalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(1.25f, 3.88f), end = Offset(1.48f, 11.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineTo(2f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEFEFEF), 1f to Color(0xFFDADADA), start = Offset(2.86f, 7f), end = Offset(3.35f, 9.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEFEFEF), 1f to Color(0xFFDADADA), start = Offset(2.86f, 7f), end = Offset(3.35f, 9.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Toolbox16!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox16: ImageVector? = null
