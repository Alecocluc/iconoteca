package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CoinMultiple16: ImageVector
    get() {
        if (_CoinMultiple16 != null) {
            return _CoinMultiple16!!
        }
        _CoinMultiple16 = ImageVector.Builder(
            name = "CoinMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(5.65f, 12.6f), end = Offset(7.3f, 16.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 13.5f)
                curveToRelative(0f, 1.38f, -2.24f, 2.5f, -5f, 2.5f)
                reflectiveCurveToRelative(-5f, -1.12f, -5f, -2.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(13.01f, 14f), end = Offset(8.7f, 6.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 11.5f)
                curveToRelative(0f, 1.38f, -2.24f, 2.5f, -5f, 2.5f)
                reflectiveCurveToRelative(-5f, -1.12f, -5f, -2.5f)
                reflectiveCurveTo(5.24f, 9f, 8f, 9f)
                reflectiveCurveToRelative(5f, 1.12f, 5f, 2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(5.65f, 8.6f), end = Offset(7.3f, 12.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 9.5f)
                curveToRelative(0f, 1.38f, -2.24f, 2.5f, -5f, 2.5f)
                reflectiveCurveToRelative(-5f, -1.12f, -5f, -2.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(13.01f, 10f), end = Offset(8.7f, 2.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 7.5f)
                curveToRelative(0f, 1.38f, -2.24f, 2.5f, -5f, 2.5f)
                reflectiveCurveTo(3f, 8.88f, 3f, 7.5f)
                reflectiveCurveTo(5.24f, 5f, 8f, 5f)
                reflectiveCurveToRelative(5f, 1.12f, 5f, 2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(5.65f, 4.6f), end = Offset(7.3f, 8.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 5.5f)
                curveTo(13f, 6.88f, 10.76f, 8f, 8f, 8f)
                reflectiveCurveTo(3f, 6.88f, 3f, 5.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(13.01f, 6f), end = Offset(8.7f, -1.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 3.5f)
                curveTo(13f, 4.88f, 10.76f, 6f, 8f, 6f)
                reflectiveCurveTo(3f, 4.88f, 3f, 3.5f)
                reflectiveCurveTo(5.24f, 1f, 8f, 1f)
                reflectiveCurveToRelative(5f, 1.12f, 5f, 2.5f)
                close()
            }
        }.build()
        return _CoinMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _CoinMultiple16: ImageVector? = null
