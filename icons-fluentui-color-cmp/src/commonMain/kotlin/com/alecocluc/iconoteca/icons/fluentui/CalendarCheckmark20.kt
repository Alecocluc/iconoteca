package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CalendarCheckmark20: ImageVector
    get() {
        if (_CalendarCheckmark20 != null) {
            return _CalendarCheckmark20!!
        }
        _CalendarCheckmark20 = ImageVector.Builder(
            name = "CalendarCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(8f, 6f), end = Offset(11.5f, 17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00DCF8FF), 1f to Color(0xB2FF6CE8), start = Offset(11.5f, 10.5f), end = Offset(13.5f, 19.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.54f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(14.5f, 15.5f), radius = 6.5f, tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(3f, 6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2764E7), start = Offset(3.56f, 3f), end = Offset(4.9f, 9.82f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                verticalLineTo(5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(10.32f, 11.69f), end = Offset(16.53f, 18.14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFE3FFD9), start = Offset(12.94f, 12.91f), end = Offset(13.95f, 17.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.85f, 12.65f)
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
        return _CalendarCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheckmark20: ImageVector? = null
