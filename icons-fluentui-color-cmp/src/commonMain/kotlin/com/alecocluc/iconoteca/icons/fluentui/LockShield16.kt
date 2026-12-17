package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LockShield16: ImageVector
    get() {
        if (_LockShield16 != null) {
            return _LockShield16!!
        }
        _LockShield16 = ImageVector.Builder(
            name = "LockShield16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC205), 1f to Color(0xFFFB5937), start = Offset(6.29f, -0.26f), end = Offset(10.67f, 7.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 3.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(14.86f, 14.63f), end = Offset(4.4f, 4.4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 4f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), center = Offset(8.5f, 10f), radius = 3.64f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 0.99f to Color(0x00EB4824), center = Offset(11.8603f, 11.9092f), radius = 5.5488f, tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 4f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF62BE55), 1f to Color(0xFF1E794A), start = Offset(10.31f, 7f), end = Offset(17.17f, 14.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.88f, 7.16f)
                curveToRelative(0.5f, 0.53f, 1.48f, 1.38f, 2.68f, 1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, 0.48f)
                verticalLineToRelative(2.33f)
                curveToRelative(0f, 3.12f, -2.78f, 4.25f, -3.39f, 4.46f)
                arcToRelative(0.34f, 0.34f, 0f, false, true, -0.22f, 0f)
                curveToRelative(-0.6f, -0.2f, -3.39f, -1.34f, -3.39f, -4.46f)
                verticalLineTo(9.19f)
                curveToRelative(0f, -0.24f, 0.2f, -0.44f, 0.44f, -0.48f)
                arcToRelative(4.95f, 4.95f, 0f, false, false, 2.68f, -1.55f)
                curveToRelative(0.2f, -0.21f, 0.56f, -0.21f, 0.76f, 0f)
                close()
            }
        }.build()
        return _LockShield16!!
    }

@Suppress("ObjectPropertyName")
private var _LockShield16: ImageVector? = null
