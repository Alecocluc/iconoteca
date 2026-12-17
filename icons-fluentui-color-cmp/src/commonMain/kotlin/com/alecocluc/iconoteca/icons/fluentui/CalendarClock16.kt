package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CalendarClock16: ImageVector
    get() {
        if (_CalendarClock16 != null) {
            return _CalendarClock16!!
        }
        _CalendarClock16 = ImageVector.Builder(
            name = "CalendarClock16",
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
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(8.5f, 6.5f), end = Offset(13f, 16.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFD1D1FF), start = Offset(11.22f, 9.46f), end = Offset(10.51f, 11.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.5f, 9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _CalendarClock16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarClock16: ImageVector? = null
