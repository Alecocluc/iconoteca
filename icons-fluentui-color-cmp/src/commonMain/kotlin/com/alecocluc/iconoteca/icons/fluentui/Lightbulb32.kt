package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Lightbulb32: ImageVector
    get() {
        if (_Lightbulb32 != null) {
            return _Lightbulb32!!
        }
        _Lightbulb32 = ImageVector.Builder(
            name = "Lightbulb32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(9.94f, 11.45f), radius = 18.6545f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(20.83f, 25.5f)
                lineToRelative(-0.4f, 1.79f)
                arcTo(3.5f, 3.5f, 0f, false, true, 17f, 30f)
                horizontalLineTo(15f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.41f, -2.71f)
                lineToRelative(-0.41f, -1.79f)
                horizontalLineToRelative(9.66f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD34719), 1f to Color(0x00D34719), start = Offset(16f, 25.5f), end = Offset(16f, 30f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(20.83f, 25.5f)
                lineToRelative(-0.4f, 1.79f)
                arcTo(3.5f, 3.5f, 0f, false, true, 17f, 30f)
                horizontalLineTo(15f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.41f, -2.71f)
                lineToRelative(-0.41f, -1.79f)
                horizontalLineToRelative(9.66f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(9.3327f, 4.8237f), radius = 25.5993f, tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 2f)
                arcToRelative(10f, 10f, 0f, false, false, -6.64f, 17.48f)
                curveToRelative(0.35f, 0.3f, 0.57f, 0.65f, 0.64f, 0.99f)
                lineToRelative(0.94f, 4.03f)
                horizontalLineToRelative(10.12f)
                lineToRelative(0.94f, -4.03f)
                curveToRelative(0.07f, -0.34f, 0.3f, -0.68f, 0.64f, -0.99f)
                arcTo(10f, 10f, 0f, false, false, 16f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC7A3), 1f to Color(0xFFFF9C70), start = Offset(15.18f, 24.79f), end = Offset(16.97f, 28.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21.18f, 24f)
                horizontalLineTo(10.82f)
                lineToRelative(0.46f, 2f)
                horizontalLineToRelative(9.44f)
                lineToRelative(0.46f, -2f)
                close()
            }
        }.build()
        return _Lightbulb32!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb32: ImageVector? = null
