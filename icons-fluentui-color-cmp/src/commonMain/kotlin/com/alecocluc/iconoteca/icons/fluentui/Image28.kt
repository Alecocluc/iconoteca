package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Image28: ImageVector
    get() {
        if (_Image28 != null) {
            return _Image28!!
        }
        _Image28 = ImageVector.Builder(
            name = "Image28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF0FAFFF), 0.53f to Color(0xFF367AF2), center = Offset(-5.64f, -9.38f), radius = 60.8336f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(11.04f, 14f), end = Offset(13.53f, 25.58f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(24.37f, 23.33f)
                lineToRelative(-8.97f, -8.76f)
                arcToRelative(2f, 2f, 0f, false, false, -2.8f, 0f)
                lineToRelative(-8.97f, 8.76f)
                curveToRelative(0.67f, 1f, 1.82f, 1.67f, 3.12f, 1.67f)
                horizontalLineToRelative(14.5f)
                curveToRelative(1.3f, 0f, 2.45f, -0.66f, 3.12f, -1.67f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(18.2f, 7.56f), end = Offset(19.66f, 12.82f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _Image28!!
    }

@Suppress("ObjectPropertyName")
private var _Image28: ImageVector? = null
