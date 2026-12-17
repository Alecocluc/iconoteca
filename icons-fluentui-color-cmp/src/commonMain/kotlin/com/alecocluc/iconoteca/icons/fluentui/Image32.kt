package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Image32: ImageVector
    get() {
        if (_Image32 != null) {
            return _Image32!!
        }
        _Image32 = ImageVector.Builder(
            name = "Image32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF0FAFFF), 0.53f to Color(0xFF367AF2), center = Offset(-7.21f, -11.63f), radius = 71.8942f, tileMode = TileMode.Clamp),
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
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(12.47f, 15.5f), end = Offset(15.6f, 29.67f), tileMode = TileMode.Clamp),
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
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(20.8f, 7.33f), end = Offset(22.99f, 15.22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 11f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
            }
        }.build()
        return _Image32!!
    }

@Suppress("ObjectPropertyName")
private var _Image32: ImageVector? = null
