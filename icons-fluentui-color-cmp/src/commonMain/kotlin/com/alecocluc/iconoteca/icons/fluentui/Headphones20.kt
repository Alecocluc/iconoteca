package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Headphones20: ImageVector
    get() {
        if (_Headphones20 != null) {
            return _Headphones20!!
        }
        _Headphones20 = ImageVector.Builder(
            name = "Headphones20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(-3.71f, 2f), end = Offset(-1.29f, 11.18f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(3f, 13f)
                lineToRelative(-1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(-1f, 1f)
                lineToRelative(-1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(-1f, 1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(16.5f, 11f), end = Offset(16.5f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.5f, 11f)
                horizontalLineTo(2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(16.5f, 11f), end = Offset(16.5f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.5f, 11f)
                horizontalLineTo(15f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(14.25f, 11f), end = Offset(14.25f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 11f)
                horizontalLineTo(4f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(14.25f, 11f), end = Offset(14.25f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 11f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _Headphones20!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones20: ImageVector? = null
