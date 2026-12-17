package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Image20: ImageVector
    get() {
        if (_Image20 != null) {
            return _Image20!!
        }
        _Image20 = ImageVector.Builder(
            name = "Image20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF0FAFFF), 0.53f to Color(0xFF367AF2), center = Offset(-2.5023f, -4.8741f), radius = 38.7123f, tileMode = TileMode.Clamp),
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
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(8.25f, 10.52f), end = Offset(9.71f, 17.34f), tileMode = TileMode.Clamp),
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
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(11.9f, 5.67f), end = Offset(13f, 9.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 7.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
        }.build()
        return _Image20!!
    }

@Suppress("ObjectPropertyName")
private var _Image20: ImageVector? = null
