package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CoinMultiple28: ImageVector
    get() {
        if (_CoinMultiple28 != null) {
            return _CoinMultiple28!!
        }
        _CoinMultiple28 = ImageVector.Builder(
            name = "CoinMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(9.77f, 20.34f), end = Offset(12.38f, 26.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 26f)
                curveToRelative(4.97f, 0f, 9f, -2.01f, 9f, -4.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 2.49f, 4.03f, 4.5f, 9f, 4.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(23.03f, 23f), end = Offset(15.26f, 10.3f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 18.5f)
                arcToRelative(9f, 4.5f, 0f, true, false, 18f, 0f)
                arcToRelative(9f, 4.5f, 0f, true, false, -18f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(9.77f, 14.34f), end = Offset(12.38f, 20.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 20f)
                curveToRelative(4.97f, 0f, 9f, -2.01f, 9f, -4.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 2.49f, 4.03f, 4.5f, 9f, 4.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(23.03f, 17f), end = Offset(15.26f, 4.3f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 12.5f)
                arcToRelative(9f, 4.5f, 0f, true, false, 18f, 0f)
                arcToRelative(9f, 4.5f, 0f, true, false, -18f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(9.77f, 8.34f), end = Offset(12.38f, 14.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 14f)
                curveToRelative(4.97f, 0f, 9f, -2.01f, 9f, -4.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 2.49f, 4.03f, 4.5f, 9f, 4.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(23.03f, 11f), end = Offset(15.26f, -1.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 6.5f)
                arcToRelative(9f, 4.5f, 0f, true, false, 18f, 0f)
                arcToRelative(9f, 4.5f, 0f, true, false, -18f, 0f)
                close()
            }
        }.build()
        return _CoinMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _CoinMultiple28: ImageVector? = null
