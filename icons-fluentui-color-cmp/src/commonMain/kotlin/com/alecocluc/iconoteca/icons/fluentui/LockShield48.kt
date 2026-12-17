package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LockShield48: ImageVector
    get() {
        if (_LockShield48 != null) {
            return _LockShield48!!
        }
        _LockShield48 = ImageVector.Builder(
            name = "LockShield48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC205), 1f to Color(0xFFFB5937), start = Offset(19.43f, 1.9f), end = Offset(31.67f, 22.11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 12f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-3f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                verticalLineToRelative(3f)
                horizontalLineTo(32f)
                verticalLineToRelative(-3f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(42.29f, 43.75f), end = Offset(13.08f, 16.56f), tileMode = TileMode.Clamp),
            ) {
                moveTo(40f, 20.25f)
                curveTo(40f, 16.8f, 37.2f, 14f, 33.75f, 14f)
                horizontalLineToRelative(-19.5f)
                arcTo(6.25f, 6.25f, 0f, false, false, 8f, 20.25f)
                verticalLineToRelative(15.5f)
                curveTo(8f, 39.2f, 10.8f, 42f, 14.25f, 42f)
                horizontalLineToRelative(19.5f)
                curveTo(37.2f, 42f, 40f, 39.2f, 40f, 35.75f)
                verticalLineToRelative(-15.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), center = Offset(25.4981f, 30.9951f), radius = 10.9202f, tileMode = TileMode.Clamp),
            ) {
                moveTo(27f, 28f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 0.99f to Color(0x00EB4824), center = Offset(34.29f, 36.17f), radius = 11.8247f, tileMode = TileMode.Clamp),
            ) {
                moveTo(40f, 20.25f)
                curveTo(40f, 16.8f, 37.2f, 14f, 33.75f, 14f)
                horizontalLineToRelative(-19.5f)
                arcTo(6.25f, 6.25f, 0f, false, false, 8f, 20.25f)
                verticalLineToRelative(15.5f)
                curveTo(8f, 39.2f, 10.8f, 42f, 14.25f, 42f)
                horizontalLineToRelative(19.5f)
                curveTo(37.2f, 42f, 40f, 39.2f, 40f, 35.75f)
                verticalLineToRelative(-15.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF62BE55), 1f to Color(0xFF1E794A), start = Offset(29.75f, 24f), end = Offset(46.03f, 45.23f), tileMode = TileMode.Clamp),
            ) {
                moveTo(41.56f, 26.77f)
                curveToRelative(-0.94f, -0.27f, -1.86f, -0.66f, -2.78f, -1.15f)
                curveToRelative(-0.77f, -0.41f, -1.52f, -0.9f, -2.28f, -1.46f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -1f, 0f)
                curveToRelative(-2.82f, 2.1f, -5.7f, 3.14f, -8.67f, 3.14f)
                arcToRelative(0.83f, 0.83f, 0f, false, false, -0.83f, 0.82f)
                verticalLineToRelative(5.78f)
                curveToRelative(0f, 1.8f, 0.36f, 3.46f, 1.06f, 4.95f)
                curveToRelative(0.47f, 0.99f, 1.09f, 1.9f, 1.86f, 2.75f)
                curveToRelative(1.6f, 1.76f, 3.87f, 3.2f, 6.77f, 4.34f)
                curveToRelative(0.2f, 0.08f, 0.42f, 0.08f, 0.62f, 0f)
                curveTo(42.7f, 43.44f, 46f, 39.4f, 46f, 33.9f)
                verticalLineToRelative(-5.77f)
                arcToRelative(0.83f, 0.83f, 0f, false, false, -0.83f, -0.83f)
                curveToRelative(-1.22f, 0f, -2.42f, -0.18f, -3.61f, -0.53f)
                close()
            }
        }.build()
        return _LockShield48!!
    }

@Suppress("ObjectPropertyName")
private var _LockShield48: ImageVector? = null
