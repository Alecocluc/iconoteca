package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LockShield32: ImageVector
    get() {
        if (_LockShield32 != null) {
            return _LockShield32!!
        }
        _LockShield32 = ImageVector.Builder(
            name = "LockShield32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC205), 1f to Color(0xFFFB5937), start = Offset(12.57f, 0.57f), end = Offset(20.53f, 15.02f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 8f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(29.71f, 31.31f), end = Offset(7.81f, 10.92f), tileMode = TileMode.Clamp),
            ) {
                moveTo(28f, 13.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 23.5f, 9f)
                horizontalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 4f, 13.5f)
                verticalLineToRelative(12f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8.5f, 30f)
                horizontalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-12f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), center = Offset(17.0003f, 22.0046f), radius = 7.2801f, tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 20f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 0.99f to Color(0x00EB4824), center = Offset(23.723f, 25.6375f), radius = 8.4203f, tileMode = TileMode.Clamp),
            ) {
                moveTo(28f, 13.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 23.5f, 9f)
                horizontalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 4f, 13.5f)
                verticalLineToRelative(12f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8.5f, 30f)
                horizontalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF62BE55), 1f to Color(0xFF1E794A), start = Offset(20.44f, 16f), end = Offset(31.66f, 29.96f), tileMode = TileMode.Clamp),
            ) {
                moveTo(25.2f, 16.27f)
                curveToRelative(0.95f, 0.88f, 2.76f, 2.3f, 4.99f, 2.58f)
                curveToRelative(0.44f, 0.06f, 0.81f, 0.4f, 0.81f, 0.8f)
                verticalLineToRelative(3.88f)
                curveToRelative(0f, 5.2f, -5.17f, 7.09f, -6.29f, 7.44f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.42f, 0f)
                curveToRelative(-1.12f, -0.35f, -6.29f, -2.24f, -6.29f, -7.44f)
                verticalLineToRelative(-3.87f)
                curveToRelative(0f, -0.42f, 0.37f, -0.75f, 0.81f, -0.8f)
                curveToRelative(2.23f, -0.3f, 4.04f, -1.7f, 4.98f, -2.6f)
                arcToRelative(1.08f, 1.08f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _LockShield32!!
    }

@Suppress("ObjectPropertyName")
private var _LockShield32: ImageVector? = null
