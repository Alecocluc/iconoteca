package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Lightbulb16: ImageVector
    get() {
        if (_Lightbulb16 != null) {
            return _Lightbulb16!!
        }
        _Lightbulb16 = ImageVector.Builder(
            name = "Lightbulb16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(4.79f, 3.7f), radius = 10.3164f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(5.44f, 11.5f)
                lineToRelative(0.38f, 1.4f)
                curveToRelative(0.17f, 0.65f, 0.77f, 1.1f, 1.44f, 1.1f)
                horizontalLineToRelative(1.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.44f, -1.1f)
                lineToRelative(0.38f, -1.4f)
                horizontalLineTo(5.44f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD34719), 1f to Color(0x00D34719), start = Offset(8f, 11.5f), end = Offset(8f, 14f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(5.44f, 11.5f)
                lineToRelative(0.38f, 1.4f)
                curveToRelative(0.17f, 0.65f, 0.77f, 1.1f, 1.44f, 1.1f)
                horizontalLineToRelative(1.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.44f, -1.1f)
                lineToRelative(0.38f, -1.4f)
                horizontalLineTo(5.44f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(4.9981f, 3.189f), radius = 10.8569f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10.56f, 11.5f)
                horizontalLineTo(5.44f)
                lineTo(5.03f, 10f)
                arcToRelative(0.65f, 0.65f, 0f, false, false, -0.19f, -0.3f)
                arcTo(4.49f, 4.49f, 0f, false, true, 8f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.16f, 7.7f)
                curveToRelative(-0.1f, 0.1f, -0.16f, 0.2f, -0.19f, 0.3f)
                lineToRelative(-0.4f, 1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC7A3), 1f to Color(0xFFFF9C70), start = Offset(7.57f, 11.4f), end = Offset(8.44f, 13.28f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10.43f, 12f)
                lineToRelative(0.27f, -1f)
                horizontalLineTo(5.3f)
                lineToRelative(0.27f, 1f)
                horizontalLineToRelative(4.86f)
                close()
            }
        }.build()
        return _Lightbulb16!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb16: ImageVector? = null
