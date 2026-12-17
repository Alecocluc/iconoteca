package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Flag20: ImageVector
    get() {
        if (_Flag20 != null) {
            return _Flag20!!
        }
        _Flag20 = ImageVector.Builder(
            name = "Flag20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFF63686E), start = Offset(5.5f, 20.5f), end = Offset(5f, 11.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.75f, 11.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(12f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFD7257D), start = Offset(1.16f, 0.14f), end = Offset(6.78f, 13.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 12.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.42f, -0.78f)
                lineTo(14.1f, 8f)
                lineToRelative(2.82f, -4.22f)
                arcTo(0.5f, 0.5f, 0f, false, false, 16.5f, 3f)
                horizontalLineToRelative(-12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(9f)
                close()
            }
        }.build()
        return _Flag20!!
    }

@Suppress("ObjectPropertyName")
private var _Flag20: ImageVector? = null
