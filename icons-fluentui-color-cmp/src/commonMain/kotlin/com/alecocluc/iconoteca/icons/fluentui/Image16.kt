package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Image16: ImageVector
    get() {
        if (_Image16 != null) {
            return _Image16!!
        }
        _Image16 = ImageVector.Builder(
            name = "Image16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF0FAFFF), 0.53f to Color(0xFF367AF2), center = Offset(-2.71f, -4.75f), radius = 33.182f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(6.29f, 8f), end = Offset(7.57f, 14.35f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.59f, 12.88f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11.5f, 14f)
                horizontalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.09f, -1.12f)
                lineTo(6.8f, 8.49f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(4.39f, 4.39f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(10.1f, 4.28f), end = Offset(10.83f, 6.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.5f, 5.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _Image16!!
    }

@Suppress("ObjectPropertyName")
private var _Image16: ImageVector? = null
