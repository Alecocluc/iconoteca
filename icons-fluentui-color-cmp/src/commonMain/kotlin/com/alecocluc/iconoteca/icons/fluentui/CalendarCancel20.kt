package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CalendarCancel20: ImageVector
    get() {
        if (_CalendarCancel20 != null) {
            return _CalendarCancel20!!
        }
        _CalendarCancel20 = ImageVector.Builder(
            name = "CalendarCancel20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFF8CD0FF), start = Offset(8f, 6f), end = Offset(11.5f, 17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 6f)
                horizontalLineTo(3f)
                verticalLineToRelative(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00DCF8FF), 1f to Color(0xB2FF6CE8), start = Offset(11.5f, 10.5f), end = Offset(13.5f, 19.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 6f)
                horizontalLineTo(3f)
                verticalLineToRelative(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.54f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(14.5f, 15.5f), radius = 6.5f, tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(17f, 6f)
                horizontalLineTo(3f)
                verticalLineToRelative(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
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
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFCA2134), start = Offset(11.41f, 10.56f), end = Offset(17.31f, 19.28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(12.98f, 14.65f), end = Offset(14.77f, 16.52f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.65f, 12.65f)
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
        return _CalendarCancel20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCancel20: ImageVector? = null
