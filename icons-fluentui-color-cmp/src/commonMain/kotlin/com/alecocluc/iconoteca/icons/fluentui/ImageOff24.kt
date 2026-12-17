package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ImageOff24: ImageVector
    get() {
        if (_ImageOff24 != null) {
            return _ImageOff24!!
        }
        _ImageOff24 = ImageVector.Builder(
            name = "ImageOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFFA9A9A9), 0.69f to Color(0xFF898989), center = Offset(-4.0748f, -7.1277f), radius = 49.7729f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE7DEDE), 1f to Color(0xFFD3D3D3), start = Offset(9.57f, 12f), end = Offset(11.59f, 21.48f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.51f, 19.46f)
                arcTo(3.25f, 3.25f, 0f, false, true, 17.75f, 21f)
                horizontalLineTo(6.25f)
                curveToRelative(-1.17f, 0f, -2.2f, -0.62f, -2.76f, -1.54f)
                lineToRelative(6.93f, -6.81f)
                lineToRelative(0.14f, -0.13f)
                curveToRelative(0.83f, -0.7f, 2.05f, -0.7f, 2.89f, 0.01f)
                lineToRelative(0.13f, 0.12f)
                lineToRelative(6.93f, 6.8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFE4E4E4), start = Offset(15.2f, 5.56f), end = Offset(16.66f, 10.82f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.46f to Color(0x00000000), 0.49f to Color(0xFF000000), 0.58f to Color(0x00000000), start = Offset(21f, 3f), end = Offset(3f, 21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE82C41), 1f to Color(0xFFAA1D2D), start = Offset(2f, -1.75f), end = Offset(18.25f, 22.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(18f, 18f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.4f)
                lineToRelative(-18f, -18f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
            }
        }.build()
        return _ImageOff24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff24: ImageVector? = null
