package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Database16: ImageVector
    get() {
        if (_Database16 != null) {
            return _Database16!!
        }
        _Database16 = ImageVector.Builder(
            name = "Database16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF367AF2), start = Offset(5.36f, 0.91f), end = Offset(12.11f, 13.24f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 12.5f)
                verticalLineToRelative(-9f)
                curveToRelative(1.06f, 0.93f, 2.86f, 1.51f, 5f, 1.51f)
                reflectiveCurveToRelative(3.94f, -0.58f, 5f, -1.51f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.43f, -2.15f, 2.5f, -5f, 2.5f)
                reflectiveCurveToRelative(-5f, -1.07f, -5f, -2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(9.55f, 4.91f), end = Offset(12.14f, 16.1f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(3f, 12.5f)
                verticalLineToRelative(-9f)
                curveToRelative(1.06f, 0.93f, 2.86f, 1.51f, 5f, 1.51f)
                reflectiveCurveToRelative(3.94f, -0.58f, 5f, -1.51f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.43f, -2.15f, 2.5f, -5f, 2.5f)
                reflectiveCurveToRelative(-5f, -1.07f, -5f, -2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF58AAFE), 1f to Color(0xFF6CE0FF), start = Offset(16.75f, 8.5f), end = Offset(10.97f, -2.02f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 3.5f)
                curveTo(13f, 4.88f, 10.76f, 6f, 8f, 6f)
                reflectiveCurveTo(3f, 4.88f, 3f, 3.5f)
                reflectiveCurveTo(5.24f, 1f, 8f, 1f)
                reflectiveCurveToRelative(5f, 1.12f, 5f, 2.5f)
                close()
            }
        }.build()
        return _Database16!!
    }

@Suppress("ObjectPropertyName")
private var _Database16: ImageVector? = null
