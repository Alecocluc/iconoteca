package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Laptop32: ImageVector
    get() {
        if (_Laptop32 != null) {
            return _Laptop32!!
        }
        _Laptop32 = ImageVector.Builder(
            name = "Laptop32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(29.91f, 27.07f), end = Offset(27.62f, 16.42f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(7.5f, 22f)
                lineToRelative(8.5f, -0.5f)
                lineToRelative(8.5f, 0.5f)
                horizontalLineToRelative(0.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.38f, 0.07f)
                lineToRelative(3.9f, 1.56f)
                curveToRelative(0.55f, 0.22f, 0.92f, 0.77f, 0.92f, 1.37f)
                horizontalLineTo(2f)
                curveToRelative(0f, -0.6f, 0.37f, -1.15f, 0.93f, -1.37f)
                lineToRelative(3.9f, -1.56f)
                arcToRelative(1f, 1f, 0f, false, true, 0.36f, -0.07f)
                horizontalLineToRelative(0.31f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFFAAB3BD), start = Offset(30f, 25.86f), end = Offset(29.74f, 22.16f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 24f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(20.8f, 6f), end = Offset(21.69f, 24.31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 9.25f)
                curveTo(4f, 7.45f, 5.46f, 6f, 7.25f, 6f)
                horizontalLineToRelative(17.5f)
                curveTo(26.55f, 6f, 28f, 7.46f, 28f, 9.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _Laptop32!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop32: ImageVector? = null
