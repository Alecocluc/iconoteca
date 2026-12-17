package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CoinMultiple32: ImageVector
    get() {
        if (_CoinMultiple32 != null) {
            return _CoinMultiple32!!
        }
        _CoinMultiple32 = ImageVector.Builder(
            name = "CoinMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(11.3f, 23.59f), end = Offset(14.3f, 30.64f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 30f)
                curveToRelative(5.52f, 0f, 10f, -2.46f, 10f, -5.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 3.04f, 4.48f, 5.5f, 10f, 5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(26.03f, 27f), end = Offset(16.16f, 12.31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 21.5f)
                arcToRelative(10f, 5.5f, 0f, true, false, 20f, 0f)
                arcToRelative(10f, 5.5f, 0f, true, false, -20f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(11.3f, 16.59f), end = Offset(14.3f, 23.64f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 23f)
                curveToRelative(5.52f, 0f, 10f, -2.46f, 10f, -5.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 3.04f, 4.48f, 5.5f, 10f, 5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(26.03f, 20f), end = Offset(16.16f, 5.31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 14.5f)
                arcToRelative(10f, 5.5f, 0f, true, false, 20f, 0f)
                arcToRelative(10f, 5.5f, 0f, true, false, -20f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(11.3f, 9.59f), end = Offset(14.3f, 16.64f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 16f)
                curveToRelative(5.52f, 0f, 10f, -2.46f, 10f, -5.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 3.04f, 4.48f, 5.5f, 10f, 5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(26.03f, 13f), end = Offset(16.16f, -1.69f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 7.5f)
                arcToRelative(10f, 5.5f, 0f, true, false, 20f, 0f)
                arcToRelative(10f, 5.5f, 0f, true, false, -20f, 0f)
                close()
            }
        }.build()
        return _CoinMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _CoinMultiple32: ImageVector? = null
