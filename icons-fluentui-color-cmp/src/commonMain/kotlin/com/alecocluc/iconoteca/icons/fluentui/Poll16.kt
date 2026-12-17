package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Poll16: ImageVector
    get() {
        if (_Poll16 != null) {
            return _Poll16!!
        }
        _Poll16 = ImageVector.Builder(
            name = "Poll16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 1f to Color(0xFFEA71EF), start = Offset(9.67f, 12.43f), end = Offset(7.53f, 0.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 3f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(14.67f, 13.17f), end = Offset(13.56f, 4.76f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0078D4), start = Offset(1.5f, 7.33f), end = Offset(9.15f, 11.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _Poll16!!
    }

@Suppress("ObjectPropertyName")
private var _Poll16: ImageVector? = null
