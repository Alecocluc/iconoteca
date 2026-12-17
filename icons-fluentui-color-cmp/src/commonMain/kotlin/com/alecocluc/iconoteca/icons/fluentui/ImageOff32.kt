package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ImageOff32: ImageVector
    get() {
        if (_ImageOff32 != null) {
            return _ImageOff32!!
        }
        _ImageOff32 = ImageVector.Builder(
            name = "ImageOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFFA9A9A9), 0.69f to Color(0xFF898989), center = Offset(-7.21f, -11.63f), radius = 71.8942f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE7DEDE), 1f to Color(0xFFD3D3D3), start = Offset(12.47f, 15.5f), end = Offset(15.6f, 29.67f), tileMode = TileMode.Clamp),
            ) {
                moveTo(28.36f, 26.82f)
                arcTo(4.5f, 4.5f, 0f, false, true, 24.5f, 29f)
                horizontalLineToRelative(-17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.86f, -2.18f)
                lineToRelative(10.6f, -10.59f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.53f, 0f)
                lineToRelative(10.59f, 10.6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFE4E4E4), start = Offset(20.8f, 7.33f), end = Offset(22.99f, 15.22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 11f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.46f to Color(0x00000000), 0.48f to Color(0xFF000000), 0.57f to Color(0x00000000), start = Offset(29f, 3f), end = Offset(3f, 29f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE82C41), 1f to Color(0xFFAA1D2D), start = Offset(2f, -3.25f), end = Offset(24.75f, 30.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.37f, 2.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(25.5f, 25.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineTo(2.37f, 4.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                close()
            }
        }.build()
        return _ImageOff32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff32: ImageVector? = null
