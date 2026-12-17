package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ImageOff20: ImageVector
    get() {
        if (_ImageOff20 != null) {
            return _ImageOff20!!
        }
        _ImageOff20 = ImageVector.Builder(
            name = "ImageOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFFA9A9A9), 0.69f to Color(0xFF898989), center = Offset(-2.5023f, -4.8741f), radius = 38.7123f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE7DEDE), 1f to Color(0xFFD3D3D3), start = Offset(8.25f, 10.52f), end = Offset(9.71f, 17.34f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(16.12f, 16.12f)
                lineToRelative(-5.24f, -5.24f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineToRelative(-5.24f, 5.24f)
                arcTo(3f, 3f, 0f, false, false, 6f, 17f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 2.12f, -0.88f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFE4E4E4), start = Offset(11.9f, 5.67f), end = Offset(13f, 9.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 7.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.46f to Color(0x00000000), 0.52f to Color(0xFF000000), 0.62f to Color(0x00000000), start = Offset(17f, 3f), end = Offset(3f, 17f), tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE82C41), 1f to Color(0xFFAA1D2D), start = Offset(2f, -1f), end = Offset(15f, 18.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(14f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.4f)
                lineToRelative(-14f, -14f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
            }
        }.build()
        return _ImageOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff20: ImageVector? = null
