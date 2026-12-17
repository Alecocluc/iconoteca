package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Poll32: ImageVector
    get() {
        if (_Poll32 != null) {
            return _Poll32!!
        }
        _Poll32 = ImageVector.Builder(
            name = "Poll32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 1f to Color(0xFFEA71EF), start = Offset(18.42f, 24.23f), end = Offset(14.22f, 2.82f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 6.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                verticalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineToRelative(-19f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(28.42f, 25.33f), end = Offset(25.9f, 8.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 12.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineToRelative(-13f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0078D4), start = Offset(2.88f, 15.58f), end = Offset(16.26f, 23.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 15f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 18.5f)
                verticalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                verticalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.5f, 15f)
                close()
            }
        }.build()
        return _Poll32!!
    }

@Suppress("ObjectPropertyName")
private var _Poll32: ImageVector? = null
