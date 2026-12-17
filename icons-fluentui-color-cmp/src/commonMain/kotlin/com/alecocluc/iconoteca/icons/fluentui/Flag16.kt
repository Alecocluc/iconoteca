package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Flag16: ImageVector
    get() {
        if (_Flag16 != null) {
            return _Flag16!!
        }
        _Flag16 = ImageVector.Builder(
            name = "Flag16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFF63686E), start = Offset(4f, 15.45f), end = Offset(3.69f, 9.66f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(0.7f, -0.29f), end = Offset(5.17f, 10.47f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 10f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(13f)
                curveToRelative(0.4f, 0f, 0.64f, 0.46f, 0.4f, 0.8f)
                lineTo(11.12f, 6f)
                lineToRelative(2.3f, 3.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.8f)
                close()
            }
        }.build()
        return _Flag16!!
    }

@Suppress("ObjectPropertyName")
private var _Flag16: ImageVector? = null
