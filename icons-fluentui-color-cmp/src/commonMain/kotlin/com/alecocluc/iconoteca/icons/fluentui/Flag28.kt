package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Flag28: ImageVector
    get() {
        if (_Flag28 != null) {
            return _Flag28!!
        }
        _Flag28 = ImageVector.Builder(
            name = "Flag28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFF63686E), start = Offset(5.5f, 27.73f), end = Offset(4.76f, 16.82f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.75f, 25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(7.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(-0.38f, -1.29f), end = Offset(7.91f, 18.98f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23.25f, 18f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(18.5f)
                curveToRelative(0.59f, 0f, 0.95f, 0.65f, 0.63f, 1.15f)
                lineToRelative(-4f, 6.35f)
                lineToRelative(4f, 6.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, 1.15f)
                close()
            }
        }.build()
        return _Flag28!!
    }

@Suppress("ObjectPropertyName")
private var _Flag28: ImageVector? = null
