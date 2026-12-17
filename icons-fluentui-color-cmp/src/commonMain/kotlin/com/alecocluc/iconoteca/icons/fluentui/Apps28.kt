package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Apps28: ImageVector
    get() {
        if (_Apps28 != null) {
            return _Apps28!!
        }
        _Apps28 = ImageVector.Builder(
            name = "Apps28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF889096), start = Offset(2f, 4f), end = Offset(12.99f, 15.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(7f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(24f, 25.18f), end = Offset(13.32f, 14.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21.75f, 14.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(13.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-9.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF55595E), 1f to Color(0xFF383B3D), start = Offset(2f, 14.5f), end = Offset(13.5f, 21.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.5f, 25f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 26f, 2f, 25.22f, 2f, 24.25f)
                verticalLineTo(15.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineTo(25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF2764E7), 1f to Color(0xFF36DFF1), start = Offset(23.51f, 12.33f), end = Offset(16.12f, 3.23f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.66f, 2.66f)
                curveToRelative(0.88f, -0.88f, 2.3f, -0.88f, 3.18f, 0f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.88f, 0.88f, 0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(-4.5f, 4.5f)
                curveToRelative(-0.88f, 0.88f, -2.3f, 0.88f, -3.18f, 0f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -3.18f)
                lineToRelative(4.5f, -4.5f)
                close()
            }
        }.build()
        return _Apps28!!
    }

@Suppress("ObjectPropertyName")
private var _Apps28: ImageVector? = null
