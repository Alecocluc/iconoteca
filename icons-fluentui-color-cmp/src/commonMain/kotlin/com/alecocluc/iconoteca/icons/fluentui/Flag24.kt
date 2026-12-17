package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Flag24: ImageVector
    get() {
        if (_Flag24 != null) {
            return _Flag24!!
        }
        _Flag24 = ImageVector.Builder(
            name = "Flag24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFF63686E), start = Offset(4.5f, 24.09f), end = Offset(4.07f, 15.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.5f, 21.25f)
                verticalLineTo(15.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.85f)
                curveToRelative(0.06f, 0.37f, 0.37f, 0.65f, 0.75f, 0.65f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(-0.94f, -0.86f), end = Offset(6.52f, 17.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(16f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(16.75f)
                curveToRelative(0.62f, 0f, 0.98f, -0.7f, 0.6f, -1.2f)
                lineTo(16.7f, 9.75f)
                lineToRelative(4.16f, -5.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.6f, -1.2f)
                horizontalLineTo(3.75f)
                close()
            }
        }.build()
        return _Flag24!!
    }

@Suppress("ObjectPropertyName")
private var _Flag24: ImageVector? = null
