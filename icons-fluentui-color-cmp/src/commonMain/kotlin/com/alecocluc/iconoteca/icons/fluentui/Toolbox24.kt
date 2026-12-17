package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Toolbox24: ImageVector
    get() {
        if (_Toolbox24 != null) {
            return _Toolbox24!!
        }
        _Toolbox24 = ImageVector.Builder(
            name = "Toolbox24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(3.43f, 4f), end = Offset(3.84f, 7.07f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 7.5f)
                verticalLineTo(6.25f)
                curveTo(7f, 5.01f, 8f, 4f, 9.25f, 4f)
                horizontalLineToRelative(5.5f)
                curveTo(15.99f, 4f, 17f, 5.01f, 17f, 6.25f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(7.5f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.12f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(0.75f, 8.31f), end = Offset(2.58f, 28.31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.25f, 20f)
                curveTo(3.01f, 20f, 2f, 18.99f, 2f, 17.75f)
                verticalLineTo(11.5f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(6.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(4.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(0.75f, 5.12f), end = Offset(1.13f, 17.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 9.25f)
                curveTo(2f, 8.01f, 3f, 7f, 4.25f, 7f)
                horizontalLineToRelative(15.5f)
                curveTo(20.99f, 7f, 22f, 8f, 22f, 9.25f)
                verticalLineTo(12f)
                horizontalLineTo(2f)
                verticalLineTo(9.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEFEFEF), 1f to Color(0xFFDADADA), start = Offset(2.57f, 10f), end = Offset(3.33f, 14.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.75f, 10f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEFEFEF), 1f to Color(0xFFDADADA), start = Offset(2.57f, 10f), end = Offset(3.33f, 14.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.25f, 10f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _Toolbox24!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox24: ImageVector? = null
