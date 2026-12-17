package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CoinMultiple48: ImageVector
    get() {
        if (_CoinMultiple48 != null) {
            return _CoinMultiple48!!
        }
        _CoinMultiple48 = ImageVector.Builder(
            name = "CoinMultiple48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(16.96f, 34.94f), end = Offset(21.01f, 45.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 36f)
                curveToRelative(0f, 4.42f, 6.72f, 8f, 15f, 8f)
                curveToRelative(8.2f, 0f, 14.88f, -3.52f, 15f, -7.88f)
                verticalLineTo(32f)
                horizontalLineTo(9f)
                verticalLineToRelative(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(39.04f, 39.99f), end = Offset(24.86f, 18.23f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 32f)
                arcToRelative(15f, 8f, 0f, true, false, 30f, 0f)
                arcToRelative(15f, 8f, 0f, true, false, -30f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(16.96f, 24.94f), end = Offset(21.01f, 35.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 26f)
                curveToRelative(0f, 4.42f, 6.72f, 8f, 15f, 8f)
                curveToRelative(8.2f, 0f, 14.88f, -3.52f, 15f, -7.88f)
                verticalLineTo(22f)
                horizontalLineTo(9f)
                verticalLineToRelative(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(39.04f, 29.99f), end = Offset(24.86f, 8.23f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 22f)
                arcToRelative(15f, 8f, 0f, true, false, 30f, 0f)
                arcToRelative(15f, 8f, 0f, true, false, -30f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(16.96f, 14.94f), end = Offset(21.01f, 25.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 16f)
                curveToRelative(0f, 4.42f, 6.72f, 8f, 15f, 8f)
                curveToRelative(8.2f, 0f, 14.88f, -3.52f, 15f, -7.88f)
                verticalLineTo(12f)
                horizontalLineTo(9f)
                verticalLineToRelative(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(39.04f, 19.99f), end = Offset(24.86f, -1.77f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 12f)
                arcToRelative(15f, 8f, 0f, true, false, 30f, 0f)
                arcToRelative(15f, 8f, 0f, true, false, -30f, 0f)
                close()
            }
        }.build()
        return _CoinMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _CoinMultiple48: ImageVector? = null
