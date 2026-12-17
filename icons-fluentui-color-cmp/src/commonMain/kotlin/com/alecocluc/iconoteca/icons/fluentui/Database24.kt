package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Database24: ImageVector
    get() {
        if (_Database24 != null) {
            return _Database24!!
        }
        _Database24 = ImageVector.Builder(
            name = "Database24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF367AF2), start = Offset(7.78f, 2.4f), end = Offset(16.43f, 20.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18.33f, 7.12f)
                arcTo(7.6f, 7.6f, 0f, false, false, 20f, 6f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 2.2f, -3.58f, 4f, -8f, 4f)
                reflectiveCurveToRelative(-8f, -1.8f, -8f, -4f)
                verticalLineTo(6f)
                curveToRelative(0.5f, 0.45f, 1.08f, 0.82f, 1.67f, 1.12f)
                curveToRelative(1.7f, 0.85f, 3.94f, 1.33f, 6.33f, 1.33f)
                curveToRelative(2.4f, 0f, 4.63f, -0.48f, 6.33f, -1.33f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(14.48f, 7.96f), end = Offset(17.65f, 23.72f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(18.33f, 7.12f)
                arcTo(7.6f, 7.6f, 0f, false, false, 20f, 6f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 2.2f, -3.58f, 4f, -8f, 4f)
                reflectiveCurveToRelative(-8f, -1.8f, -8f, -4f)
                verticalLineTo(6f)
                curveToRelative(0.5f, 0.45f, 1.08f, 0.82f, 1.67f, 1.12f)
                curveToRelative(1.7f, 0.85f, 3.94f, 1.33f, 6.33f, 1.33f)
                curveToRelative(2.4f, 0f, 4.63f, -0.48f, 6.33f, -1.33f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF58AAFE), 1f to Color(0xFF6CE0FF), start = Offset(26f, 14f), end = Offset(16.75f, -2.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 10f)
                curveToRelative(4.42f, 0f, 8f, -1.8f, 8f, -4f)
                reflectiveCurveToRelative(-3.58f, -4f, -8f, -4f)
                reflectiveCurveToRelative(-8f, 1.8f, -8f, 4f)
                reflectiveCurveToRelative(3.58f, 4f, 8f, 4f)
                close()
            }
        }.build()
        return _Database24!!
    }

@Suppress("ObjectPropertyName")
private var _Database24: ImageVector? = null
