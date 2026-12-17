package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Apps20: ImageVector
    get() {
        if (_Apps20 != null) {
            return _Apps20!!
        }
        _Apps20 = ImageVector.Builder(
            name = "Apps20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF889096), start = Offset(3f, 3f), end = Offset(9.98f, 10.48f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineTo(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(17f, 16.46f), end = Offset(10.05f, 9.98f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.5f, 9.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-5.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF55595E), 1f to Color(0xFF383B3D), start = Offset(3f, 9.5f), end = Offset(10.5f, 14.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineTo(16f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2764E7), 1f to Color(0xFF36DFF1), start = Offset(16.56f, 8.15f), end = Offset(12.12f, 2.68f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.94f, 2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(2.5f, -2.5f)
                close()
            }
        }.build()
        return _Apps20!!
    }

@Suppress("ObjectPropertyName")
private var _Apps20: ImageVector? = null
