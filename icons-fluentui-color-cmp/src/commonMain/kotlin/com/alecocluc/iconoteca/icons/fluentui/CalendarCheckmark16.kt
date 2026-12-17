package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CalendarCheckmark16: ImageVector
    get() {
        if (_CalendarCheckmark16 != null) {
            return _CalendarCheckmark16!!
        }
        _CalendarCheckmark16 = ImageVector.Builder(
            name = "CalendarCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(6.29f, 4.5f), end = Offset(9.33f, 13.99f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 11.5f)
                verticalLineToRelative(-6f)
                lineToRelative(-6f, -1f)
                lineToRelative(-6f, 1f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00DCF8FF), 1f to Color(0xB2FF6CE8), start = Offset(9.29f, 8.39f), end = Offset(11.02f, 16.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 11.5f)
                verticalLineToRelative(-6f)
                lineToRelative(-6f, -1f)
                lineToRelative(-6f, 1f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(11.86f, 12.7f), radius = 6.797f, tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(14f, 11.5f)
                verticalLineToRelative(-6f)
                lineToRelative(-6f, -1f)
                lineToRelative(-6f, 1f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2764E7), start = Offset(2.48f, 2f), end = Offset(4.03f, 8.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineTo(4.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(7.32f, 8.69f), end = Offset(13.53f, 15.14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFE3FFD9), start = Offset(9.94f, 9.91f), end = Offset(10.95f, 14.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.85f, 9.65f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                lineToRelative(2.65f, -2.64f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _CalendarCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheckmark16: ImageVector? = null
