package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Lightbulb28: ImageVector
    get() {
        if (_Lightbulb28 != null) {
            return _Lightbulb28!!
        }
        _Lightbulb28 = ImageVector.Builder(
            name = "Lightbulb28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(8.4598f, 7.4475f), radius = 18.4961f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(18.42f, 21.5f)
                lineToRelative(-0.48f, 2f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.16f, 2.5f)
                horizontalLineToRelative(-1.56f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.16f, -2.5f)
                lineToRelative(-0.48f, -2f)
                horizontalLineToRelative(8.84f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD34719), 1f to Color(0x00D34719), start = Offset(14f, 21.5f), end = Offset(14f, 26f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(18.42f, 21.5f)
                lineToRelative(-0.48f, 2f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.16f, 2.5f)
                horizontalLineToRelative(-1.56f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.16f, -2.5f)
                lineToRelative(-0.48f, -2f)
                horizontalLineToRelative(8.84f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(7.9968f, 4.3825f), radius = 21.7139f, tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 2f)
                arcToRelative(9f, 9f, 0f, false, false, -5.8f, 15.89f)
                curveToRelative(0.41f, 0.34f, 0.69f, 0.74f, 0.79f, 1.16f)
                lineTo(9.46f, 21f)
                horizontalLineToRelative(9.08f)
                lineToRelative(0.47f, -1.95f)
                curveToRelative(0.1f, -0.42f, 0.38f, -0.82f, 0.78f, -1.16f)
                arcTo(9f, 9f, 0f, false, false, 14f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC7A3), 1f to Color(0xFFFF9C70), start = Offset(13.26f, 21.1f), end = Offset(14.45f, 24.04f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18.66f, 20.5f)
                horizontalLineTo(9.34f)
                lineTo(9.7f, 22f)
                horizontalLineToRelative(8.6f)
                lineToRelative(0.36f, -1.5f)
                close()
            }
        }.build()
        return _Lightbulb28!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb28: ImageVector? = null
