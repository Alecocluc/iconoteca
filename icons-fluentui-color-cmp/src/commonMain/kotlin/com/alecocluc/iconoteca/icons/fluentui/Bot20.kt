package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Bot20: ImageVector
    get() {
        if (_Bot20 != null) {
            return _Bot20!!
        }
        _Bot20 = ImageVector.Builder(
            name = "Bot20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.54f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(0.5f, 9.5f), radius = 18.08f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10.25f, 18f)
                curveToRelative(2.62f, -0.04f, 4.2f, -0.6f, 5.12f, -1.44f)
                arcTo(3.52f, 3.52f, 0f, false, false, 16.5f, 14f)
                horizontalLineToRelative(0.01f)
                verticalLineToRelative(-0.69f)
                curveToRelative(0f, -1f, -0.81f, -1.8f, -1.8f, -1.8f)
                horizontalLineToRelative(-3.2f)
                verticalLineToRelative(-0.01f)
                horizontalLineTo(5.3f)
                curveToRelative(-0.99f, 0f, -1.8f, 0.81f, -1.8f, 1.81f)
                verticalLineToRelative(0.7f)
                curveToRelative(0.04f, 0.77f, 0.25f, 1.75f, 1.13f, 2.55f)
                curveToRelative(0.93f, 0.84f, 2.5f, 1.4f, 5.12f, 1.44f)
                horizontalLineToRelative(0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(10f, 10.73f), end = Offset(12.94f, 21.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.25f, 18f)
                curveToRelative(2.62f, -0.04f, 4.2f, -0.6f, 5.12f, -1.44f)
                arcTo(3.52f, 3.52f, 0f, false, false, 16.5f, 14f)
                horizontalLineToRelative(0.01f)
                verticalLineToRelative(-0.69f)
                curveToRelative(0f, -1f, -0.81f, -1.8f, -1.8f, -1.8f)
                horizontalLineToRelative(-3.2f)
                verticalLineToRelative(-0.01f)
                horizontalLineTo(5.3f)
                curveToRelative(-0.99f, 0f, -1.8f, 0.81f, -1.8f, 1.81f)
                verticalLineToRelative(0.7f)
                curveToRelative(0.04f, 0.77f, 0.25f, 1.75f, 1.13f, 2.55f)
                curveToRelative(0.93f, 0.84f, 2.5f, 1.4f, 5.12f, 1.44f)
                horizontalLineToRelative(0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF8B52F4), 1f to Color(0xFF3D35B1), start = Offset(9.48f, 2f), end = Offset(10.53f, 3.23f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.54f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(1.4968f, -0.0011f), radius = 16.9824f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 4.5f)
                curveTo(5f, 3.67f, 5.67f, 3f, 6.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 8.5f)
                verticalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFF9DCFA), start = Offset(11.47f, 5.58f), end = Offset(12.99f, 8.19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 5.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFF9DCFA), start = Offset(7.47f, 5.58f), end = Offset(8.99f, 8.19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 6.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
            }
        }.build()
        return _Bot20!!
    }

@Suppress("ObjectPropertyName")
private var _Bot20: ImageVector? = null
