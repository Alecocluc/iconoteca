package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Library24: ImageVector
    get() {
        if (_Library24 != null) {
            return _Library24!!
        }
        _Library24 = ImageVector.Builder(
            name = "Library24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF2764E7), start = Offset(-1.75f, 3f), end = Offset(2.7f, 26.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 3f)
                curveTo(6.33f, 3f, 7f, 3.67f, 7f, 4.5f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 19.5f)
                verticalLineToRelative(-15f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF2764E7), start = Offset(-1.75f, 3f), end = Offset(2.7f, 26.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.5f, 3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 19.5f)
                verticalLineToRelative(-15f)
                curveTo(8f, 3.67f, 8.67f, 3f, 9.5f, 3f)
                horizontalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF2764E7), start = Offset(-1.75f, 3f), end = Offset(2.7f, 26.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 18.64f)
                lineTo(18.78f, 6.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.82f, -1.08f)
                lineToRelative(-1.88f, 0.49f)
                arcTo(1.5f, 1.5f, 0f, false, false, 14f, 7.35f)
                lineToRelative(3.21f, 12.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.83f, 1.08f)
                lineToRelative(1.88f, -0.48f)
                arcTo(1.5f, 1.5f, 0f, false, false, 22f, 18.64f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(8f, 2.18f), end = Offset(13.97f, 4.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(8f, 2.18f), end = Offset(13.97f, 4.43f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(14.98f, 11.18f)
                lineToRelative(4.79f, -1.22f)
                lineToRelative(-0.5f, -1.93f)
                lineToRelative(-4.79f, 1.21f)
                lineToRelative(0.5f, 1.94f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(8f, 2.18f), end = Offset(13.97f, 4.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 6f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _Library24!!
    }

@Suppress("ObjectPropertyName")
private var _Library24: ImageVector? = null
