package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ClockAlarm16: ImageVector
    get() {
        if (_ClockAlarm16 != null) {
            return _ClockAlarm16!!
        }
        _ClockAlarm16 = ImageVector.Builder(
            name = "ClockAlarm16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(14.81f, 6.91f), end = Offset(10.14f, 3.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.89f, 6.58f)
                arcTo(2.5f, 2.5f, 0f, true, false, 9.25f, 3.4f)
                curveToRelative(1.67f, 0.4f, 3.02f, 1.6f, 3.64f, 3.18f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.64f to Color(0xFFFF6F47), 0.94f to Color(0x00FF6F47), center = Offset(8.4f, 8.4f), radius = 7.3539f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12.89f, 6.58f)
                arcTo(2.5f, 2.5f, 0f, true, false, 9.25f, 3.4f)
                curveToRelative(1.67f, 0.4f, 3.02f, 1.6f, 3.64f, 3.18f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(6.92f, 6.91f), end = Offset(2.25f, 3.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.75f, 3.4f)
                arcTo(5.26f, 5.26f, 0f, false, false, 3.1f, 6.58f)
                arcTo(2.5f, 2.5f, 0f, true, true, 6.75f, 3.4f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.66f to Color(0xFFFF6F47), 0.95f to Color(0x00FF6F47), center = Offset(8.4f, 8.4f), radius = 7.3539f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6.75f, 3.4f)
                arcTo(5.26f, 5.26f, 0f, false, false, 3.1f, 6.58f)
                arcTo(2.5f, 2.5f, 0f, true, true, 6.75f, 3.4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(2.5f, 10.64f), end = Offset(2.97f, 14.78f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(3.35f, 13.85f)
                lineToRelative(1.5f, -1.5f)
                lineToRelative(-0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(2.5f, 10.64f), end = Offset(2.97f, 14.78f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(13.35f, 13.15f)
                lineToRelative(-1.5f, -1.5f)
                lineToRelative(-0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(4.33f, 2.39f), end = Offset(9.83f, 14.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.5f, 8.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFDEDEFF), start = Offset(4.87f, 3.02f), end = Offset(10.74f, 15.54f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(8.4f, 5.42f), end = Offset(10.29f, 8.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 5.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcTo(0.5f, 0.5f, 0f, false, true, 7f, 9f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ClockAlarm16!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm16: ImageVector? = null
