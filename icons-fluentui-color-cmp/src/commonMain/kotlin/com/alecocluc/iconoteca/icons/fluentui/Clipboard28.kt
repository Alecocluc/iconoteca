package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Clipboard28: ImageVector
    get() {
        if (_Clipboard28 != null) {
            return _Clipboard28!!
        }
        _Clipboard28 = ImageVector.Builder(
            name = "Clipboard28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(5f, 6.2f), end = Offset(22.55f, 26.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 4f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 6.75f)
                verticalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.25f, 26f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 23.25f)
                verticalLineTo(6.75f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0A1852), 0.97f to Color(0x000A1852), center = Offset(14f, 2.78f), radius = 7.5398f, tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(5f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 4f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 6.75f)
                verticalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.25f, 26f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 23.25f)
                verticalLineTo(6.75f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0A1852), 1f to Color(0x000A1852), center = Offset(14f, 5.08f), radius = 3.3818f, tileMode = TileMode.Clamp),
                fillAlpha = 0.4f,
            ) {
                moveTo(5f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 4f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 6.75f)
                verticalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.25f, 26f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 23.25f)
                verticalLineTo(6.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE06B), 1f to Color(0xFFFAB500), start = Offset(14f, 2f), end = Offset(14f, 7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                close()
            }
        }.build()
        return _Clipboard28!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard28: ImageVector? = null
