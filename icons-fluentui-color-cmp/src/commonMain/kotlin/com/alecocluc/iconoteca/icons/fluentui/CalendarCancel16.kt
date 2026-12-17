package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CalendarCancel16: ImageVector
    get() {
        if (_CalendarCancel16 != null) {
            return _CalendarCancel16!!
        }
        _CalendarCancel16 = ImageVector.Builder(
            name = "CalendarCancel16",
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
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFCA2134), start = Offset(8.41f, 7.56f), end = Offset(14.31f, 16.28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(9.98f, 11.65f), end = Offset(11.77f, 13.52f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.65f, 9.65f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.15f, 1.14f)
                lineToRelative(1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-1.14f, 1.15f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.15f, -1.14f)
                lineToRelative(-1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.14f, -1.15f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _CalendarCancel16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCancel16: ImageVector? = null
