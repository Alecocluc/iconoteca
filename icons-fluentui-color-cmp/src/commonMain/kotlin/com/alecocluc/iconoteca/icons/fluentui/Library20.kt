package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Library20: ImageVector
    get() {
        if (_Library20 != null) {
            return _Library20!!
        }
        _Library20 = ImageVector.Builder(
            name = "Library20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF2764E7), start = Offset(7.52f, 4.99f), end = Offset(9.5f, 22.35f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 3.5f)
                curveTo(2f, 2.67f, 2.67f, 2f, 3.5f, 2f)
                horizontalLineToRelative(1f)
                curveTo(5.33f, 2f, 6f, 2.67f, 6f, 3.5f)
                verticalLineToRelative(12.98f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineTo(3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF2764E7), start = Offset(7.52f, 4.99f), end = Offset(9.5f, 22.35f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 3.5f)
                curveTo(7f, 2.67f, 7.67f, 2f, 8.5f, 2f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(12.98f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineTo(3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF2764E7), start = Offset(7.52f, 4.99f), end = Offset(9.5f, 22.35f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.72f, 6.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.87f, -1.1f)
                lineToRelative(-0.75f, 0.2f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12.04f, 7f)
                lineToRelative(2f, 9.8f)
                curveToRelative(0.18f, 0.84f, 1.02f, 1.36f, 1.85f, 1.15f)
                lineToRelative(0.98f, -0.25f)
                curveToRelative(0.79f, -0.2f, 1.27f, -1f, 1.1f, -1.78f)
                lineToRelative(-2.25f, -9.76f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(7f, 4.09f), end = Offset(11f, 6.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 7f)
                horizontalLineTo(2f)
                verticalLineTo(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(7f, 4.09f), end = Offset(11f, 6.5f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(12.32f, 8.36f)
                lineToRelative(3.73f, -0.76f)
                lineToRelative(0.45f, 1.95f)
                lineToRelative(-3.78f, 0.76f)
                lineToRelative(-0.4f, -1.95f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(7f, 4.09f), end = Offset(11f, 6.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 7f)
                horizontalLineToRelative(4f)
                verticalLineTo(5f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _Library20!!
    }

@Suppress("ObjectPropertyName")
private var _Library20: ImageVector? = null
