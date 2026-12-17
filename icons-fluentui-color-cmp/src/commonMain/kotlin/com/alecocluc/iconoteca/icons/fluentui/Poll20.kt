package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Poll20: ImageVector
    get() {
        if (_Poll20 != null) {
            return _Poll20!!
        }
        _Poll20 = ImageVector.Builder(
            name = "Poll20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6D37CD), 1f to Color(0xFFEA71EF), start = Offset(11.67f, 15.07f), end = Offset(8.9f, 1.97f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE23CB4), 1f to Color(0xFFEA71EF), start = Offset(17.67f, 15.8f), end = Offset(16.08f, 5.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 8f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0078D4), start = Offset(2.5f, 10.33f), end = Offset(10.15f, 14.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Poll20!!
    }

@Suppress("ObjectPropertyName")
private var _Poll20: ImageVector? = null
