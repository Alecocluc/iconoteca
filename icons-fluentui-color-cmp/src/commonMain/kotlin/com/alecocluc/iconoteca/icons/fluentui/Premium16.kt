package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Premium16: ImageVector
    get() {
        if (_Premium16 != null) {
            return _Premium16!!
        }
        _Premium16 = ImageVector.Builder(
            name = "Premium16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF29C3FF), start = Offset(5.83f, 0.22f), end = Offset(3.51f, 5.76f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.62f, 2f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, 0.28f)
                lineToRelative(-2f, 4f)
                horizontalLineToRelative(4.5f)
                lineTo(6.63f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF102784), start = Offset(11.37f, 2f), end = Offset(14f, 8.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.44f, 6.28f)
                lineTo(9.38f, 2f)
                horizontalLineToRelative(3.12f)
                curveToRelative(0.19f, 0f, 0.36f, 0.1f, 0.45f, 0.28f)
                lineToRelative(2f, 4f)
                horizontalLineToRelative(-4.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF3BD5FF), 1f to Color(0xFF367AF2), start = Offset(8f, 2f), end = Offset(8f, 7.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.01f, 2.38f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.49f, 0.38f)
                lineToRelative(1f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.01f, 0.12f)
                horizontalLineTo(5f)
                lineToRelative(0.01f, -0.12f)
                lineToRelative(1f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF6CE0FF), start = Offset(2.3f, 4.2f), end = Offset(7.82f, 14.84f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.57f, 6f)
                horizontalLineTo(1.19f)
                lineToRelative(-0.14f, 0.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, 0.54f)
                lineToRelative(6.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.77f, 0f)
                lineTo(5.57f, 6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1B44B1), 1f to Color(0xFF2052CB), start = Offset(16.74f, 1.5f), end = Offset(8.52f, 13.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.62f, 14.83f)
                lineTo(10.43f, 6f)
                horizontalLineToRelative(4.38f)
                lineToRelative(0.14f, 0.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, 0.54f)
                lineToRelative(-6.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.77f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2052CB), 1f to Color(0xFF0FAFFF), start = Offset(8f, 2.85f), end = Offset(8f, 15f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(5.11f, 6f)
                lineToRelative(-0.1f, 0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.01f, 0.27f)
                lineToRelative(2.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.96f, 0f)
                lineToRelative(2.5f, -8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.27f)
                lineTo(10.9f, 6f)
                horizontalLineTo(5.11f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(-0.42f, -10.24f), end = Offset(10.76f, 16.05f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(3.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, 0.28f)
                lineToRelative(-2f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, 0.54f)
                lineToRelative(6.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.78f, 0f)
                lineToRelative(6.5f, -8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, -0.54f)
                lineToRelative(-2f, -4f)
                arcTo(0.5f, 0.5f, 0f, false, false, 12.5f, 2f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Premium16!!
    }

@Suppress("ObjectPropertyName")
private var _Premium16: ImageVector? = null
