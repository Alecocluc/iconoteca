package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Image24: ImageVector
    get() {
        if (_Image24 != null) {
            return _Image24!!
        }
        _Image24 = ImageVector.Builder(
            name = "Image24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF0FAFFF), 0.53f to Color(0xFF367AF2), center = Offset(-4.0748f, -7.1277f), radius = 49.7729f, tileMode = TileMode.Clamp),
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
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(9.57f, 12f), end = Offset(11.59f, 21.48f), tileMode = TileMode.Clamp),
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
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(15.2f, 5.56f), end = Offset(16.66f, 10.82f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
        }.build()
        return _Image24!!
    }

@Suppress("ObjectPropertyName")
private var _Image24: ImageVector? = null
