package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Toolbox32: ImageVector
    get() {
        if (_Toolbox32 != null) {
            return _Toolbox32!!
        }
        _Toolbox32 = ImageVector.Builder(
            name = "Toolbox32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(4f, 3f), end = Offset(4.72f, 7.8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 6.25f)
                curveTo(9f, 4.45f, 10.46f, 3f, 12.25f, 3f)
                horizontalLineToRelative(7.5f)
                curveTo(21.55f, 3f, 23f, 4.46f, 23f, 6.25f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6.25f)
                curveTo(21f, 5.56f, 20.44f, 5f, 19.75f, 5f)
                horizontalLineToRelative(-7.5f)
                curveTo(11.56f, 5f, 11f, 5.56f, 11f, 6.25f)
                verticalLineTo(8.5f)
                horizontalLineTo(9f)
                verticalLineTo(6.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.12f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(0.25f, 10.81f), end = Offset(3.07f, 40.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.25f, 28f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 24.75f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(0.25f, 5f), end = Offset(0.94f, 24.14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 11.25f)
                curveTo(2f, 9.45f, 3.46f, 8f, 5.25f, 8f)
                horizontalLineToRelative(21.5f)
                curveTo(28.55f, 8f, 30f, 9.46f, 30f, 11.25f)
                verticalLineTo(16f)
                horizontalLineTo(2f)
                verticalLineToRelative(-4.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEFEFEF), 1f to Color(0xFFDADADA), start = Offset(4f, 13f), end = Offset(4.86f, 18.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEFEFEF), 1f to Color(0xFFDADADA), start = Offset(4f, 13f), end = Offset(4.86f, 18.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _Toolbox32!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox32: ImageVector? = null
