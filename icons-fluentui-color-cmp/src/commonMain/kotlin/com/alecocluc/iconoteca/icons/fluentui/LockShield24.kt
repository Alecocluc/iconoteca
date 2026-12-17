package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LockShield24: ImageVector
    get() {
        if (_LockShield24 != null) {
            return _LockShield24!!
        }
        _LockShield24 = ImageVector.Builder(
            name = "LockShield24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC205), 1f to Color(0xFFFB5937), start = Offset(9.71f, 0.95f), end = Offset(15.83f, 11.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(16f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(21.14f, 21.88f), end = Offset(6.54f, 8.28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 10.25f)
                curveTo(20f, 8.45f, 18.54f, 7f, 16.75f, 7f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 10.25f)
                verticalLineToRelative(7.5f)
                curveTo(4f, 19.55f, 5.46f, 21f, 7.25f, 21f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-7.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), center = Offset(12.749f, 15.4976f), radius = 5.4601f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 15.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 0.99f to Color(0x00EB4824), center = Offset(17.1394f, 18.077f), radius = 6.4645f, tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 10.25f)
                curveTo(20f, 8.45f, 18.54f, 7f, 16.75f, 7f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 10.25f)
                verticalLineToRelative(7.5f)
                curveTo(4f, 19.55f, 5.46f, 21f, 7.25f, 21f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF62BE55), 1f to Color(0xFF1E794A), start = Offset(14.69f, 12f), end = Offset(23.01f, 21.77f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.99f, 12.2f)
                curveToRelative(0.65f, 0.65f, 1.9f, 1.68f, 3.45f, 1.9f)
                curveToRelative(0.3f, 0.04f, 0.56f, 0.28f, 0.56f, 0.58f)
                verticalLineToRelative(2.84f)
                curveToRelative(0f, 3.82f, -3.58f, 5.2f, -4.35f, 5.46f)
                curveToRelative(-0.1f, 0.03f, -0.2f, 0.03f, -0.3f, 0f)
                curveToRelative(-0.77f, -0.26f, -4.35f, -1.64f, -4.35f, -5.46f)
                verticalLineToRelative(-2.84f)
                curveToRelative(0f, -0.3f, 0.25f, -0.54f, 0.56f, -0.59f)
                arcToRelative(6.44f, 6.44f, 0f, false, false, 3.45f, -1.9f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, 0.98f, 0f)
                close()
            }
        }.build()
        return _LockShield24!!
    }

@Suppress("ObjectPropertyName")
private var _LockShield24: ImageVector? = null
