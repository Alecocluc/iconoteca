package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Flag32: ImageVector
    get() {
        if (_Flag32 != null) {
            return _Flag32!!
        }
        _Flag32 = ImageVector.Builder(
            name = "Flag32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFF63686E), start = Offset(7f, 32.21f), end = Offset(6.24f, 19.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 29f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(-0.25f, -2.14f), end = Offset(9.69f, 22.18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 4.5f)
                curveTo(5f, 3.67f, 5.67f, 3f, 6.5f, 3f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, false, true, 0.8f, 1.6f)
                lineTo(23.25f, 12f)
                lineToRelative(5.55f, 7.4f)
                arcTo(1f, 1f, 0f, false, true, 28f, 21f)
                horizontalLineTo(6.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 19.5f)
                verticalLineToRelative(-15f)
                close()
            }
        }.build()
        return _Flag32!!
    }

@Suppress("ObjectPropertyName")
private var _Flag32: ImageVector? = null
