package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Laptop24: ImageVector
    get() {
        if (_Laptop24 != null) {
            return _Laptop24!!
        }
        _Laptop24 = ImageVector.Builder(
            name = "Laptop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(22f, 18.91f), end = Offset(20.77f, 12.25f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(6.25f, 16f)
                lineToRelative(5.75f, -0.53f)
                lineToRelative(5.75f, 0.53f)
                horizontalLineToRelative(0.07f)
                arcToRelative(1f, 1f, 0f, false, true, 0.35f, 0.06f)
                lineToRelative(3.12f, 1.18f)
                curveToRelative(0.43f, 0.15f, 0.7f, 0.56f, 0.71f, 1.01f)
                horizontalLineTo(2f)
                curveToRelative(0f, -0.45f, 0.28f, -0.85f, 0.7f, -1.01f)
                lineToRelative(3.13f, -1.18f)
                arcToRelative(1f, 1f, 0f, false, true, 0.35f, -0.06f)
                horizontalLineToRelative(0.07f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFFAAB3BD), start = Offset(22f, 18.89f), end = Offset(21.79f, 16.12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.75f, 17.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(15.2f, 4f), end = Offset(15.95f, 17.72f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(11.5f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 16f, 4f, 15f, 4f, 13.75f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _Laptop24!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop24: ImageVector? = null
