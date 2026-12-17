package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ClockAlarm24: ImageVector
    get() {
        if (_ClockAlarm24 != null) {
            return _ClockAlarm24!!
        }
        _ClockAlarm24 = ImageVector.Builder(
            name = "ClockAlarm24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(22.21f, 9.37f), end = Offset(15.21f, 3.64f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.1f, 9.4f)
                arcToRelative(4f, 4f, 0f, true, false, -5.5f, -5.5f)
                curveToRelative(2.6f, 0.84f, 4.66f, 2.9f, 5.5f, 5.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.64f to Color(0xFFFF6F47), 0.94f to Color(0x00FF6F47), center = Offset(12.5996f, 11.5981f), radius = 11.0309f, tileMode = TileMode.Clamp),
            ) {
                moveTo(20.1f, 9.4f)
                arcToRelative(4f, 4f, 0f, true, false, -5.5f, -5.5f)
                curveToRelative(2.6f, 0.84f, 4.66f, 2.9f, 5.5f, 5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(10.38f, 9.37f), end = Offset(3.38f, 3.64f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.4f, 3.9f)
                arcToRelative(8.52f, 8.52f, 0f, false, false, -5.5f, 5.5f)
                arcToRelative(4f, 4f, 0f, true, true, 5.5f, -5.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.66f to Color(0xFFFF6F47), 0.95f to Color(0x00FF6F47), center = Offset(12.5962f, 11.5975f), radius = 11.0309f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9.4f, 3.9f)
                arcToRelative(8.52f, 8.52f, 0f, false, false, -5.5f, 5.5f)
                arcToRelative(4f, 4f, 0f, true, true, 5.5f, -5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(3f, 15.24f), end = Offset(3.85f, 22.32f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(4.28f, 20.78f)
                lineToRelative(2.75f, -2.75f)
                lineToRelative(-1.06f, -1.06f)
                lineToRelative(-2.75f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(3f, 15.24f), end = Offset(3.85f, 22.32f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(20.78f, 19.72f)
                lineToRelative(-2.75f, -2.75f)
                lineToRelative(-1.06f, 1.06f)
                lineToRelative(2.75f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(6f, 2f), end = Offset(15f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21f, 12f)
                arcToRelative(9f, 9f, 0f, true, true, -18f, 0f)
                arcToRelative(9f, 9f, 0f, false, true, 18f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFDEDEFF), start = Offset(6.78f, 2.87f), end = Offset(16.57f, 23.74f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19.5f, 12f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(12.6f, 7.13f), end = Offset(15.43f, 11.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.25f, 7f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ClockAlarm24!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm24: ImageVector? = null
