package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Apps32: ImageVector
    get() {
        if (_Apps32 != null) {
            return _Apps32!!
        }
        _Apps32 = ImageVector.Builder(
            name = "Apps32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF889096), start = Offset(3f, 3f), end = Offset(15.96f, 16.96f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(29f, 28f), end = Offset(16f, 15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(26f, 15f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF55595E), 1f to Color(0xFF383B3D), start = Offset(3f, 15f), end = Offset(17f, 24f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 28f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2764E7), 1f to Color(0xFF36DFF1), start = Offset(27.4f, 13.63f), end = Offset(18.9f, 3.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.2f, 2.95f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.6f, 0f)
                lineToRelative(4.25f, 4.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 4.6f)
                lineToRelative(-4.25f, 4.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineToRelative(-4.25f, -4.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(4.25f, -4.25f)
                close()
            }
        }.build()
        return _Apps32!!
    }

@Suppress("ObjectPropertyName")
private var _Apps32: ImageVector? = null
