package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Laptop28: ImageVector
    get() {
        if (_Laptop28 != null) {
            return _Laptop28!!
        }
        _Laptop28 = ImageVector.Builder(
            name = "Laptop28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(26f, 21.9f), end = Offset(24.98f, 15.25f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(6.75f, 19f)
                lineToRelative(7.25f, -0.5f)
                lineToRelative(7.25f, 0.5f)
                horizontalLineToRelative(0.57f)
                arcToRelative(1f, 1f, 0f, false, true, 0.35f, 0.06f)
                lineToRelative(3.12f, 1.18f)
                curveToRelative(0.43f, 0.15f, 0.7f, 0.56f, 0.71f, 1.01f)
                horizontalLineTo(2f)
                curveToRelative(0f, -0.45f, 0.28f, -0.85f, 0.7f, -1.01f)
                lineToRelative(3.13f, -1.18f)
                arcToRelative(1f, 1f, 0f, false, true, 0.35f, -0.06f)
                horizontalLineToRelative(0.57f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFFAAB3BD), start = Offset(26f, 21.89f), end = Offset(25.83f, 19.12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 21.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(18f, 5f), end = Offset(18.82f, 21.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6.75f, 5f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 24f, 7.75f)
                verticalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21.25f, 19f)
                horizontalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4f, 16.25f)
                verticalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _Laptop28!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop28: ImageVector? = null
