package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Bot24: ImageVector
    get() {
        if (_Bot24 != null) {
            return _Bot24!!
        }
        _Bot24 = ImageVector.Builder(
            name = "Bot24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.54f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(0.31f, 11.54f), radius = 22.2527f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 14f)
                curveTo(19f, 14f, 20f, 15f, 20f, 16.25f)
                verticalLineToRelative(0.9f)
                curveToRelative(0f, 1.1f, -0.47f, 2.14f, -1.3f, 2.85f)
                curveToRelative(-1.57f, 1.34f, -3.81f, 2f, -6.7f, 2f)
                reflectiveCurveToRelative(-5.13f, -0.66f, -6.7f, -2f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4f, 17.16f)
                verticalLineToRelative(-0.91f)
                curveTo(4f, 15.01f, 5.01f, 14f, 6.25f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(12f, 13.05f), end = Offset(15.62f, 26.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 14f)
                curveTo(19f, 14f, 20f, 15f, 20f, 16.25f)
                verticalLineToRelative(0.9f)
                curveToRelative(0f, 1.1f, -0.47f, 2.14f, -1.3f, 2.85f)
                curveToRelative(-1.57f, 1.34f, -3.81f, 2f, -6.7f, 2f)
                reflectiveCurveToRelative(-5.13f, -0.66f, -6.7f, -2f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4f, 17.16f)
                verticalLineToRelative(-0.91f)
                curveTo(4f, 15.01f, 5.01f, 14f, 6.25f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF8B52F4), 1f to Color(0xFF3D35B1), start = Offset(11.21f, 2f), end = Offset(12.98f, 3.87f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2.5f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(3.15f)
                arcTo(0.75f, 0.75f, 0f, false, false, 12f, 2.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.54f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(1.8f, 0.57f), radius = 19.9992f, tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 6.25f)
                curveTo(18f, 5.01f, 17f, 4f, 15.75f, 4f)
                horizontalLineToRelative(-7.5f)
                curveTo(7.01f, 4f, 6f, 5f, 6f, 6.25f)
                verticalLineToRelative(3.5f)
                curveTo(6f, 10.99f, 7f, 12f, 8.25f, 12f)
                horizontalLineToRelative(7.5f)
                curveTo(16.99f, 12f, 18f, 11f, 18f, 9.75f)
                verticalLineToRelative(-3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFF9DCFA), start = Offset(13.59f, 6.6f), end = Offset(15.48f, 9.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.24f, 6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFF9DCFA), start = Offset(9.09f, 6.6f), end = Offset(10.99f, 9.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.75f, 6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _Bot24!!
    }

@Suppress("ObjectPropertyName")
private var _Bot24: ImageVector? = null
