package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Apps48: ImageVector
    get() {
        if (_Apps48 != null) {
            return _Apps48!!
        }
        _Apps48 = ImageVector.Builder(
            name = "Apps48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF889096), start = Offset(6f, 6.18f), end = Offset(23.97f, 25.16f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 10f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(11f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(42f, 40.64f), end = Offset(24.36f, 23f), tileMode = TileMode.Clamp),
            ) {
                moveTo(38f, 23f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(11f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF55595E), 1f to Color(0xFF383B3D), start = Offset(6f, 23f), end = Offset(25f, 35.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(25f, 41f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(10f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(17f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(17f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2764E7), 1f to Color(0xFF36DFF1), start = Offset(40.13f, 20.59f), end = Offset(28.18f, 5.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(30.25f, 5.24f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 6.01f, 0.03f)
                lineToRelative(6.47f, 6.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -0.02f, 6.01f)
                lineToRelative(-6.5f, 6.45f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -6f, -0.02f)
                lineToRelative(-6.47f, -6.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 0.02f, -6.02f)
                lineToRelative(6.5f, -6.45f)
                close()
            }
        }.build()
        return _Apps48!!
    }

@Suppress("ObjectPropertyName")
private var _Apps48: ImageVector? = null
