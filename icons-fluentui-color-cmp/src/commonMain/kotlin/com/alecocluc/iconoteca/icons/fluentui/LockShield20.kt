package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LockShield20: ImageVector
    get() {
        if (_LockShield20 != null) {
            return _LockShield20!!
        }
        _LockShield20 = ImageVector.Builder(
            name = "LockShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFFC205), 1f to Color(0xFFFB5937), start = Offset(8f, 0.5f), end = Offset(14.04f, 9.67f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1.73f)
                horizontalLineTo(6.5f)
                verticalLineTo(5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                verticalLineToRelative(1.73f)
                horizontalLineTo(12f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(18f, 18.75f), end = Offset(5.47f, 6.84f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), center = Offset(10.5f, 13f), radius = 3.64f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 0.99f to Color(0x00EB4824), center = Offset(14.5f, 15.5f), radius = 6.5f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF62BE55), 1f to Color(0xFF1E794A), start = Offset(12.5f, 9f), end = Offset(20.02f, 17.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 18.52f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, -3f, -4.58f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.54f)
                arcToRelative(5.7f, 5.7f, 0f, false, false, 3.06f, -1.72f)
                arcTo(0.6f, 0.6f, 0f, false, true, 15f, 9f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.44f, 0.18f)
                arcToRelative(5.7f, 5.7f, 0f, false, false, 3.06f, 1.72f)
                curveToRelative(0.27f, 0.04f, 0.5f, 0.26f, 0.5f, 0.54f)
                verticalLineTo(14f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, -3f, 4.52f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -1f, 0.4f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -1f, -0.4f)
                close()
            }
        }.build()
        return _LockShield20!!
    }

@Suppress("ObjectPropertyName")
private var _LockShield20: ImageVector? = null
