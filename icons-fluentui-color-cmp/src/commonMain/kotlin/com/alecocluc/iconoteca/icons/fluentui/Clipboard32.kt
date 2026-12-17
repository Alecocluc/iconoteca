package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Clipboard32: ImageVector
    get() {
        if (_Clipboard32 != null) {
            return _Clipboard32!!
        }
        _Clipboard32 = ImageVector.Builder(
            name = "Clipboard32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF0094F0), start = Offset(5f, 6.6f), end = Offset(25.63f, 31.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 4f)
                horizontalLineToRelative(15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 26.5f)
                verticalLineToRelative(-19f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0A1852), 0.97f to Color(0x000A1852), center = Offset(16f, 2.56f), radius = 8.9107f, tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(5f, 7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 4f)
                horizontalLineToRelative(15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 26.5f)
                verticalLineToRelative(-19f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF0A1852), 1f to Color(0x000A1852), center = Offset(16f, 5.27f), radius = 3.9966f, tileMode = TileMode.Clamp),
                fillAlpha = 0.4f,
            ) {
                moveTo(5f, 7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 4f)
                horizontalLineToRelative(15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 26.5f)
                verticalLineToRelative(-19f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFE06B), 1f to Color(0xFFFAB500), start = Offset(16f, 2f), end = Offset(16f, 8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                horizontalLineToRelative(-6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                close()
            }
        }.build()
        return _Clipboard32!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard32: ImageVector? = null
