package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Laptop20: ImageVector
    get() {
        if (_Laptop20 != null) {
            return _Laptop20!!
        }
        _Laptop20 = ImageVector.Builder(
            name = "Laptop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(18f, 15.98f), end = Offset(17.2f, 11.16f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(4.5f, 14f)
                lineToRelative(5f, -0.5f)
                lineToRelative(6f, 0.5f)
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
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFFAAB3BD), start = Offset(18f, 15.93f), end = Offset(17.88f, 14.08f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.5f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(12.8f, 5f), end = Offset(13.28f, 15.3f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.5f, 5f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-11f)
                close()
            }
        }.build()
        return _Laptop20!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop20: ImageVector? = null
