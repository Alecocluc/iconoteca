package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CoinMultiple20: ImageVector
    get() {
        if (_CoinMultiple20 != null) {
            return _CoinMultiple20!!
        }
        _CoinMultiple20 = ImageVector.Builder(
            name = "CoinMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(7.18f, 14.85f), end = Offset(9.22f, 19.31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 15.5f)
                curveToRelative(0f, 1.93f, -2.69f, 3.5f, -6f, 3.5f)
                reflectiveCurveToRelative(-6f, -1.57f, -6f, -3.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(16.02f, 17f), end = Offset(9.6f, 8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 13.5f)
                curveToRelative(0f, 1.93f, -2.69f, 3.5f, -6f, 3.5f)
                reflectiveCurveToRelative(-6f, -1.57f, -6f, -3.5f)
                reflectiveCurveTo(6.69f, 10f, 10f, 10f)
                reflectiveCurveToRelative(6f, 1.57f, 6f, 3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(7.18f, 10.85f), end = Offset(9.22f, 15.31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 11.5f)
                curveToRelative(0f, 1.93f, -2.69f, 3.5f, -6f, 3.5f)
                reflectiveCurveToRelative(-6f, -1.57f, -6f, -3.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(16.02f, 13f), end = Offset(9.6f, 4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 9.5f)
                curveToRelative(0f, 1.93f, -2.69f, 3.5f, -6f, 3.5f)
                reflectiveCurveToRelative(-6f, -1.57f, -6f, -3.5f)
                reflectiveCurveTo(6.69f, 6f, 10f, 6f)
                reflectiveCurveToRelative(6f, 1.57f, 6f, 3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(7.18f, 6.85f), end = Offset(9.22f, 11.31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 7.5f)
                curveToRelative(0f, 1.93f, -2.69f, 3.5f, -6f, 3.5f)
                reflectiveCurveTo(4f, 9.43f, 4f, 7.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(16.02f, 9f), end = Offset(9.6f, 0f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 5.5f)
                curveTo(16f, 7.43f, 13.31f, 9f, 10f, 9f)
                reflectiveCurveTo(4f, 7.43f, 4f, 5.5f)
                reflectiveCurveTo(6.69f, 2f, 10f, 2f)
                reflectiveCurveToRelative(6f, 1.57f, 6f, 3.5f)
                close()
            }
        }.build()
        return _CoinMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _CoinMultiple20: ImageVector? = null
