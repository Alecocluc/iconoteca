package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Lightbulb20: ImageVector
    get() {
        if (_Lightbulb20 != null) {
            return _Lightbulb20!!
        }
        _Lightbulb20 = ImageVector.Builder(
            name = "Lightbulb20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(6f, 3.57f), radius = 14.2991f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12.69f, 16.6f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -1.67f, 1.4f)
                horizontalLineTo(9.13f)
                curveToRelative(-0.82f, 0f, -1.54f, -0.52f, -1.78f, -1.26f)
                lineToRelative(-0.04f, -0.14f)
                lineToRelative(-0.5f, -2.1f)
                horizontalLineToRelative(6.38f)
                lineToRelative(-0.5f, 2.1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD34719), 1f to Color(0x00D34719), start = Offset(10f, 14.5f), end = Offset(10f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.69f, 16.6f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -1.67f, 1.4f)
                horizontalLineTo(9.13f)
                curveToRelative(-0.82f, 0f, -1.54f, -0.52f, -1.78f, -1.26f)
                lineToRelative(-0.04f, -0.14f)
                lineToRelative(-0.5f, -2.1f)
                horizontalLineToRelative(6.38f)
                lineToRelative(-0.5f, 2.1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(6f, 3.57f), radius = 14.2991f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6.8f, 14.5f)
                horizontalLineToRelative(6.4f)
                lineToRelative(0.45f, -1.93f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0.06f, -0.1f)
                curveTo(15.23f, 11.07f, 16f, 9.51f, 16f, 7.8f)
                arcTo(5.9f, 5.9f, 0f, false, false, 10f, 2f)
                curveTo(6.69f, 2f, 4f, 4.6f, 4f, 7.8f)
                curveToRelative(0f, 1.71f, 0.78f, 3.28f, 2.29f, 4.67f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0.06f, 0.1f)
                lineToRelative(0.46f, 1.93f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC7A3), 1f to Color(0xFFFF9C70), start = Offset(9.48f, 14.4f), end = Offset(10.23f, 16.4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.93f, 15f)
                horizontalLineToRelative(6.14f)
                lineToRelative(0.24f, -1f)
                horizontalLineTo(6.7f)
                lineToRelative(0.24f, 1f)
                close()
            }
        }.build()
        return _Lightbulb20!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb20: ImageVector? = null
