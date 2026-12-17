package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Database20: ImageVector
    get() {
        if (_Database20 != null) {
            return _Database20!!
        }
        _Database20 = ImageVector.Builder(
            name = "Database20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF367AF2), start = Offset(6.83f, 2.22f), end = Offset(14.11f, 16.45f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.69f, 6.02f)
                curveToRelative(0.47f, -0.24f, 0.93f, -0.54f, 1.31f, -0.9f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.66f, -2.69f, 3f, -6f, 3f)
                reflectiveCurveToRelative(-6f, -1.34f, -6f, -3f)
                verticalLineTo(5.12f)
                curveToRelative(0.38f, 0.36f, 0.84f, 0.66f, 1.31f, 0.9f)
                curveTo(6.56f, 6.64f, 8.22f, 7f, 10f, 7f)
                curveToRelative(1.78f, 0f, 3.44f, -0.36f, 4.69f, -0.98f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(11.86f, 6.7f), end = Offset(14.58f, 19.31f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(14.69f, 6.02f)
                curveToRelative(0.47f, -0.24f, 0.93f, -0.54f, 1.31f, -0.9f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.66f, -2.69f, 3f, -6f, 3f)
                reflectiveCurveToRelative(-6f, -1.34f, -6f, -3f)
                verticalLineTo(5.12f)
                curveToRelative(0.38f, 0.36f, 0.84f, 0.66f, 1.31f, 0.9f)
                curveTo(6.56f, 6.64f, 8.22f, 7f, 10f, 7f)
                curveToRelative(1.78f, 0f, 3.44f, -0.36f, 4.69f, -0.98f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF58AAFE), 1f to Color(0xFF6CE0FF), start = Offset(20.5f, 11f), end = Offset(13.57f, -1.62f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 8f)
                curveToRelative(3.31f, 0f, 6f, -1.34f, 6f, -3f)
                reflectiveCurveToRelative(-2.69f, -3f, -6f, -3f)
                reflectiveCurveToRelative(-6f, 1.34f, -6f, 3f)
                reflectiveCurveToRelative(2.69f, 3f, 6f, 3f)
                close()
            }
        }.build()
        return _Database20!!
    }

@Suppress("ObjectPropertyName")
private var _Database20: ImageVector? = null
