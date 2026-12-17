package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Warning32: ImageVector
    get() {
        if (_Warning32 != null) {
            return _Warning32!!
        }
        _Warning32 = ImageVector.Builder(
            name = "Warning32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(6.38f, -2.06f), end = Offset(22.71f, 31.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.94f, 3.8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 6.12f, 0f)
                lineToRelative(10.5f, 19f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.07f, 5.2f)
                horizontalLineTo(5.51f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.07f, -5.2f)
                lineToRelative(10.5f, -19f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(12.67f, 9f), end = Offset(20.07f, 22.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.25f, 22f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(16f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _Warning32!!
    }

@Suppress("ObjectPropertyName")
private var _Warning32: ImageVector? = null
