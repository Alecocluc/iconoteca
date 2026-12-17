package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Premium20: ImageVector
    get() {
        if (_Premium20 != null) {
            return _Premium20!!
        }
        _Premium20 = ImageVector.Builder(
            name = "Premium20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF102784), start = Offset(13.5f, 3f), end = Offset(17.5f, 12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, 0.69f)
                lineToRelative(2f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, 0.31f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, -0.76f)
                lineToRelative(-3f, -5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF29C3FF), start = Offset(8f, 0.5f), end = Offset(4.5f, 8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, 0.24f)
                lineToRelative(-3f, 5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 2.5f, 9f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.31f)
                lineToRelative(2f, -5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8.5f, 3f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3BD5FF), 1f to Color(0xFF367AF2), start = Offset(10f, 3f), end = Offset(10f, 10.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, 0.31f)
                lineToRelative(-2f, 5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6.5f, 9f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.69f)
                lineToRelative(-2f, -5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11.5f, 3f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1B44B1), 1f to Color(0xFF2052CB), start = Offset(20f, 3f), end = Offset(11f, 17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.32f)
                lineToRelative(-3.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.5f)
                lineToRelative(7.5f, -9f)
                arcTo(0.5f, 0.5f, 0f, false, false, 17.5f, 8f)
                horizontalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF6CE0FF), start = Offset(3.5f, 6f), end = Offset(9.5f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.38f, 0.82f)
                lineToRelative(7.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, -0.5f)
                lineToRelative(-3.5f, -9f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6.5f, 8f)
                horizontalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2052CB), 1f to Color(0xFF0FAFFF), start = Offset(10f, 4.5f), end = Offset(10f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.16f, 8f)
                reflectiveCurveToRelative(-0.22f, 0.39f, -0.13f, 0.68f)
                lineToRelative(3.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, 0f)
                lineToRelative(3.5f, -9f)
                curveToRelative(0.12f, -0.32f, -0.13f, -0.68f, -0.13f, -0.68f)
                horizontalLineTo(6.16f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(0.38f, -11.13f), end = Offset(13.37f, 19.13f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(5.07f, 3.24f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                curveToRelative(0.18f, 0f, 0.34f, 0.1f, 0.43f, 0.24f)
                lineToRelative(3f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, 0.58f)
                lineToRelative(-7.5f, 9f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, -0.04f, 0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.73f, -0.04f)
                lineToRelative(-7.5f, -9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.04f, -0.58f)
                lineToRelative(3f, -5f)
                close()
            }
        }.build()
        return _Premium20!!
    }

@Suppress("ObjectPropertyName")
private var _Premium20: ImageVector? = null
