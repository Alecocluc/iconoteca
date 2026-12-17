package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Flag48: ImageVector
    get() {
        if (_Flag48 != null) {
            return _Flag48!!
        }
        _Flag48 = ImageVector.Builder(
            name = "Flag48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFF63686E), start = Offset(10f, 48.18f), end = Offset(8.97f, 31.48f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.75f, 44f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(31f)
                horizontalLineTo(10f)
                verticalLineToRelative(11.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(-0.16f, -1.71f), end = Offset(15.05f, 34.47f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 7.25f)
                curveTo(7.5f, 6.56f, 8.06f, 6f, 8.75f, 6f)
                horizontalLineToRelative(32.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1f, 1.99f)
                lineTo(33.8f, 19.5f)
                lineToRelative(8.46f, 11.51f)
                arcTo(1.25f, 1.25f, 0f, false, true, 41.25f, 33f)
                horizontalLineTo(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineTo(7.25f)
                close()
            }
        }.build()
        return _Flag48!!
    }

@Suppress("ObjectPropertyName")
private var _Flag48: ImageVector? = null
