package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Laptop16: ImageVector
    get() {
        if (_Laptop16 != null) {
            return _Laptop16!!
        }
        _Laptop16 = ImageVector.Builder(
            name = "Laptop16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(14f, 12.98f), end = Offset(12.95f, 8.26f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(4.5f, 11f)
                lineToRelative(3.5f, -0.5f)
                lineToRelative(3.5f, 0.5f)
                horizontalLineToRelative(0.26f)
                arcToRelative(1f, 1f, 0f, false, true, 0.45f, 0.1f)
                lineToRelative(1.34f, 0.68f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.45f, 0.72f)
                horizontalLineTo(2f)
                curveToRelative(0f, -0.3f, 0.17f, -0.59f, 0.45f, -0.72f)
                lineToRelative(1.34f, -0.67f)
                arcToRelative(1f, 1f, 0f, false, true, 0.45f, -0.11f)
                horizontalLineToRelative(0.26f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFFAAB3BD), start = Offset(14f, 12.93f), end = Offset(13.85f, 11.08f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-11f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(10f, 4f), end = Offset(10.41f, 12.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 5.5f)
                curveTo(3f, 4.67f, 3.67f, 4f, 4.5f, 4f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 9.5f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Laptop16!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop16: ImageVector? = null
