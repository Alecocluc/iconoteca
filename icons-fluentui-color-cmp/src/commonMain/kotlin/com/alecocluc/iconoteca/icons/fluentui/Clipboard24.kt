package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Clipboard24: ImageVector
    get() {
        if (_Clipboard24 != null) {
            return _Clipboard24!!
        }
        _Clipboard24 = ImageVector.Builder(
            name = "Clipboard24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(4f, 5.8f), end = Offset(18.15f, 23.48f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(11.5f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0A1852), 0.9f to Color(0x000A1852), center = Offset(12f, 3f), radius = 6.1689f, tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(4f, 6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(11.5f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0A1852), 1f to Color(0x000A1852), center = Offset(12f, 4.62f), radius = 2.7933f, tileMode = TileMode.Clamp),
                fillAlpha = 0.4f,
            ) {
                moveTo(4f, 6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(11.5f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE06B), 1f to Color(0xFFFAB500), start = Offset(12f, 2f), end = Offset(12f, 6.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 4.25f)
                curveTo(8f, 5.49f, 9f, 6.5f, 10.25f, 6.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                horizontalLineToRelative(-3.5f)
                curveTo(9.01f, 2f, 8f, 3f, 8f, 4.25f)
                close()
            }
        }.build()
        return _Clipboard24!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard24: ImageVector? = null
