package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Database32: ImageVector
    get() {
        if (_Database32 != null) {
            return _Database32!!
        }
        _Database32 = ImageVector.Builder(
            name = "Database32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF367AF2), start = Offset(10.19f, 1.82f), end = Offset(22.98f, 27.51f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 10.12f)
                curveToRelative(3.26f, 0f, 6.3f, -0.6f, 8.6f, -1.64f)
                curveToRelative(0.83f, -0.37f, 1.67f, -0.87f, 2.4f, -1.48f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 2.76f, -4.92f, 5f, -11f, 5f)
                reflectiveCurveTo(5f, 27.76f, 5f, 25f)
                verticalLineTo(7f)
                curveToRelative(0.73f, 0.61f, 1.57f, 1.1f, 2.4f, 1.48f)
                arcToRelative(21.33f, 21.33f, 0f, false, false, 8.6f, 1.64f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(19.4f, 9.82f), end = Offset(24.15f, 32.39f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(16f, 10.12f)
                curveToRelative(3.26f, 0f, 6.3f, -0.6f, 8.6f, -1.64f)
                curveToRelative(0.83f, -0.37f, 1.67f, -0.87f, 2.4f, -1.48f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 2.76f, -4.92f, 5f, -11f, 5f)
                reflectiveCurveTo(5f, 27.76f, 5f, 25f)
                verticalLineTo(7f)
                curveToRelative(0.73f, 0.61f, 1.57f, 1.1f, 2.4f, 1.48f)
                arcToRelative(21.33f, 21.33f, 0f, false, false, 8.6f, 1.64f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF58AAFE), 1f to Color(0xFF6CE0FF), start = Offset(35.25f, 17f), end = Offset(24.3f, -4.92f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 7f)
                curveToRelative(0f, -2.76f, 4.92f, -5f, 11f, -5f)
                reflectiveCurveToRelative(11f, 2.24f, 11f, 5f)
                reflectiveCurveToRelative(-4.92f, 5f, -11f, 5f)
                reflectiveCurveTo(5f, 9.76f, 5f, 7f)
                close()
            }
        }.build()
        return _Database32!!
    }

@Suppress("ObjectPropertyName")
private var _Database32: ImageVector? = null
