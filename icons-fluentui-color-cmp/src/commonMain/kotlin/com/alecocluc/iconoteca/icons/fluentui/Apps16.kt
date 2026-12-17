package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Apps16: ImageVector
    get() {
        if (_Apps16 != null) {
            return _Apps16!!
        }
        _Apps16 = ImageVector.Builder(
            name = "Apps16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF889096), start = Offset(2f, 3f), end = Offset(8f, 9f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 4.5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(3f)
                curveTo(7.33f, 3f, 8f, 3.67f, 8f, 4.5f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(13f, 13.57f), end = Offset(7.43f, 8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.5f, 8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF55595E), 1f to Color(0xFF383B3D), start = Offset(2f, 8f), end = Offset(8f, 11.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 12.5f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2764E7), 1f to Color(0xFF36DFF1), start = Offset(12.9f, 7.06f), end = Offset(9.18f, 2.47f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.7f, 2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.11f, 0f)
                lineToRelative(1.75f, 1.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.13f)
                lineToRelative(-1.75f, 1.74f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 0f)
                lineTo(7.94f, 6.31f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineTo(9.7f, 2.44f)
                close()
            }
        }.build()
        return _Apps16!!
    }

@Suppress("ObjectPropertyName")
private var _Apps16: ImageVector? = null
