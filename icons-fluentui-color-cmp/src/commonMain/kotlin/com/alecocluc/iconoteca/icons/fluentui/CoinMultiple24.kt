package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CoinMultiple24: ImageVector
    get() {
        if (_CoinMultiple24 != null) {
            return _CoinMultiple24!!
        }
        _CoinMultiple24 = ImageVector.Builder(
            name = "CoinMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(8.71f, 17.47f), end = Offset(10.84f, 22.44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 22f)
                curveToRelative(3.87f, 0f, 7f, -1.8f, 7f, -4f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 2.2f, 3.13f, 4f, 7f, 4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(19.02f, 20f), end = Offset(11.74f, 9.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 16f)
                arcToRelative(7f, 4f, 0f, true, false, 14f, 0f)
                arcToRelative(7f, 4f, 0f, true, false, -14f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(8.71f, 12.47f), end = Offset(10.84f, 17.44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 17f)
                curveToRelative(3.87f, 0f, 7f, -1.8f, 7f, -4f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 2.2f, 3.13f, 4f, 7f, 4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(19.02f, 15f), end = Offset(11.74f, 4.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 11f)
                arcToRelative(7f, 4f, 0f, true, false, 14f, 0f)
                arcToRelative(7f, 4f, 0f, true, false, -14f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(8.71f, 7.47f), end = Offset(10.84f, 12.44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 12f)
                curveToRelative(3.87f, 0f, 7f, -1.8f, 7f, -4f)
                verticalLineTo(6f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 2.2f, 3.13f, 4f, 7f, 4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(19.02f, 10f), end = Offset(11.74f, -0.42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 6f)
                arcToRelative(7f, 4f, 0f, true, false, 14f, 0f)
                arcToRelative(7f, 4f, 0f, true, false, -14f, 0f)
                close()
            }
        }.build()
        return _CoinMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _CoinMultiple24: ImageVector? = null
