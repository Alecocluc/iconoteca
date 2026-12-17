package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AlertBadge32: ImageVector
    get() {
        if (_AlertBadge32 != null) {
            return _AlertBadge32!!
        }
        _AlertBadge32 = ImageVector.Builder(
            name = "AlertBadge32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(16f, 22.86f), end = Offset(16.03f, 28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 24f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(24.24f, 20.89f), end = Offset(8.48f, 5.77f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 13f)
                arcToRelative(9f, 9f, 0f, false, true, 18f, 0f)
                verticalLineToRelative(3.8f)
                lineToRelative(1.93f, 4.83f)
                arcTo(1f, 1f, 0f, false, true, 26f, 23f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.93f, -1.37f)
                lineTo(7f, 16.8f)
                verticalLineTo(13f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.25f to Color(0xFFFFE994), 0.65f to Color(0x00FFE994), center = Offset(23.94f, 9.34f), radius = 8.0942f, tileMode = TileMode.Clamp),
                fillAlpha = 0.2f,
            ) {
                moveTo(7f, 13f)
                arcToRelative(9f, 9f, 0f, false, true, 18f, 0f)
                verticalLineToRelative(3.8f)
                lineToRelative(1.93f, 4.83f)
                arcTo(1f, 1f, 0f, false, true, 26f, 23f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.93f, -1.37f)
                lineTo(7f, 16.8f)
                verticalLineTo(13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF212121)),
            ) {
                moveTo(27f, 9f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFB91D6B), start = Offset(21.21f, 7.13f), end = Offset(25.93f, 10.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(27f, 9f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
        }.build()
        return _AlertBadge32!!
    }

@Suppress("ObjectPropertyName")
private var _AlertBadge32: ImageVector? = null
