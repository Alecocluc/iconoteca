package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.WeatherSunnyLow24: ImageVector
    get() {
        if (_WeatherSunnyLow24 != null) {
            return _WeatherSunnyLow24!!
        }
        _WeatherSunnyLow24 = ImageVector.Builder(
            name = "WeatherSunnyLow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE580), 0.27f to Color(0xFFFFBF70), 0.57f to Color(0xFFFFA342), 0.96f to Color(0xFFFA6673), start = Offset(10.31f, 6.09f), end = Offset(14.51f, 14.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.13f, 14f)
                arcTo(5.49f, 5.49f, 0f, false, false, 12f, 6.5f)
                arcTo(5.5f, 5.5f, 0f, false, false, 6.87f, 14f)
                horizontalLineToRelative(10.26f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.06f to Color(0xFF0FAFFF), 1f to Color(0xFF0094F0), start = Offset(0.53f, 13f), end = Offset(22f, 13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.06f to Color(0xFF0FAFFF), 1f to Color(0xFF0094F0), start = Offset(0.53f, 13f), end = Offset(22f, 13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 17f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.06f to Color(0xFF0FAFFF), 1f to Color(0xFF0094F0), start = Offset(0.53f, 13f), end = Offset(22f, 13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE580), 0.27f to Color(0xFFFFBF70), 0.57f to Color(0xFFFFA342), 0.82f to Color(0xFFFA6673), start = Offset(9.7f, 1.7f), end = Offset(12.93f, 13.08f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.25f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE580), 0.27f to Color(0xFFFFBF70), 0.57f to Color(0xFFFFA342), 0.82f to Color(0xFFFA6673), start = Offset(9.7f, 1.7f), end = Offset(12.93f, 13.08f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.8f, 4.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(1f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.4f)
                lineToRelative(-1f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE580), 0.27f to Color(0xFFFFBF70), 0.57f to Color(0xFFFFA342), 0.82f to Color(0xFFFA6673), start = Offset(9.7f, 1.7f), end = Offset(12.93f, 13.08f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19.2f, 4.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-1f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.4f)
                lineToRelative(1f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
            }
        }.build()
        return _WeatherSunnyLow24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSunnyLow24: ImageVector? = null
