package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Clipboard48: ImageVector
    get() {
        if (_Clipboard48 != null) {
            return _Clipboard48!!
        }
        _Clipboard48 = ImageVector.Builder(
            name = "Clipboard48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(8f, 10.7f), end = Offset(37.24f, 46.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 11.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12.5f, 7f)
                horizontalLineToRelative(23f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(28f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-23f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8f, 39.5f)
                verticalLineToRelative(-28f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0A1852), 0.97f to Color(0x000A1852), center = Offset(24f, 4.94f), radius = 12.6806f, tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(8f, 11.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12.5f, 7f)
                horizontalLineToRelative(23f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(28f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-23f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8f, 39.5f)
                verticalLineToRelative(-28f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0A1852), 1f to Color(0x000A1852), center = Offset(24f, 8.81f), radius = 5.6875f, tileMode = TileMode.Clamp),
                fillAlpha = 0.4f,
            ) {
                moveTo(8f, 11.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12.5f, 7f)
                horizontalLineToRelative(23f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(28f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-23f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8f, 39.5f)
                verticalLineToRelative(-28f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE06B), 1f to Color(0xFFFAB500), start = Offset(24f, 4f), end = Offset(24f, 12.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 8.25f)
                curveTo(16f, 5.9f, 17.9f, 4f, 20.25f, 4f)
                horizontalLineToRelative(7.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 0f, 8.5f)
                horizontalLineToRelative(-7.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 16f, 8.25f)
                close()
            }
        }.build()
        return _Clipboard48!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard48: ImageVector? = null
