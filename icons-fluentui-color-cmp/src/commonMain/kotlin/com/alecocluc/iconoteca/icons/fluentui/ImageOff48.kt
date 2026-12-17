package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ImageOff48: ImageVector
    get() {
        if (_ImageOff48 != null) {
            return _ImageOff48!!
        }
        _ImageOff48 = ImageVector.Builder(
            name = "ImageOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFFA9A9A9), 0.69f to Color(0xFF898989), center = Offset(-8.1418f, -14.2516f), radius = 99.5459f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE7DEDE), 1f to Color(0xFFD3D3D3), start = Offset(19.19f, 24f), end = Offset(23.29f, 42.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(40.83f, 39.38f)
                lineTo(26.47f, 25.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.95f, 0f)
                lineTo(7.17f, 39.39f)
                arcTo(6.24f, 6.24f, 0f, false, false, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveToRelative(2.1f, 0f, 3.95f, -1.03f, 5.08f, -2.62f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFE4E4E4), start = Offset(29.4f, 12.11f), end = Offset(32.32f, 22.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(27f, 17f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.47f to Color(0x00000000), 0.49f to Color(0xFF000000), 0.57f to Color(0x05000000), 0.62f to Color(0x00000000), start = Offset(42f, 6f), end = Offset(6f, 42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE82C41), 1f to Color(0xFFAA1D2D), start = Offset(4f, -3.5f), end = Offset(36.5f, 45.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.44f, 4.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(37f, 37f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.12f)
                lineToRelative(-37f, -37f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                close()
            }
        }.build()
        return _ImageOff48!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff48: ImageVector? = null
