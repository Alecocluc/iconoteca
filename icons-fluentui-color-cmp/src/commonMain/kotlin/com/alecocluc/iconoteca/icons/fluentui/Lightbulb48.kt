package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Lightbulb48: ImageVector
    get() {
        if (_Lightbulb48 != null) {
            return _Lightbulb48!!
        }
        _Lightbulb48 = ImageVector.Builder(
            name = "Lightbulb48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(14.9f, 15.14f), radius = 28.9188f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(31.26f, 37f)
                lineToRelative(-0.87f, 3.43f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.6f, 3.57f)
                horizontalLineToRelative(-3.57f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.6f, -3.57f)
                lineTo(16.73f, 37f)
                horizontalLineToRelative(14.52f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD34719), 1f to Color(0x00D34719), start = Offset(24f, 37f), end = Offset(24f, 44f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(31.26f, 37f)
                lineToRelative(-0.87f, 3.43f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.6f, 3.57f)
                horizontalLineToRelative(-3.57f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.6f, -3.57f)
                lineTo(16.73f, 37f)
                horizontalLineToRelative(14.52f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(14.3323f, 8.0277f), radius = 36.4552f, tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 4f)
                arcToRelative(14.5f, 14.5f, 0f, false, false, -9.79f, 25.2f)
                curveToRelative(0.45f, 0.4f, 0.75f, 0.87f, 0.87f, 1.34f)
                lineToRelative(1.4f, 5.46f)
                horizontalLineToRelative(15.04f)
                lineToRelative(1.4f, -5.46f)
                curveToRelative(0.12f, -0.47f, 0.42f, -0.93f, 0.87f, -1.34f)
                arcTo(14.5f, 14.5f, 0f, false, false, 24f, 4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC7A3), 1f to Color(0xFFFF9C70), start = Offset(22.79f, 36.49f), end = Offset(24.79f, 41.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(31.65f, 35.5f)
                horizontalLineToRelative(-15.3f)
                lineTo(17f, 38f)
                horizontalLineToRelative(14.02f)
                lineToRelative(0.64f, -2.5f)
                close()
            }
        }.build()
        return _Lightbulb48!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb48: ImageVector? = null
