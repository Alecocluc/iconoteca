package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ClockAlarm32: ImageVector
    get() {
        if (_ClockAlarm32 != null) {
            return _ClockAlarm32!!
        }
        _ClockAlarm32 = ImageVector.Builder(
            name = "ClockAlarm32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(30.11f, 12.83f), end = Offset(20.77f, 5.19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(26.4f, 12.4f)
                arcToRelative(5f, 5f, 0f, true, false, -6.8f, -6.8f)
                arcToRelative(11.03f, 11.03f, 0f, false, true, 6.8f, 6.8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.64f to Color(0xFFFF6F47), 0.94f to Color(0x00FF6F47), center = Offset(17.2902f, 15.8022f), radius = 14.7078f, tileMode = TileMode.Clamp),
            ) {
                moveTo(26.4f, 12.4f)
                arcToRelative(5f, 5f, 0f, true, false, -6.8f, -6.8f)
                arcToRelative(11.03f, 11.03f, 0f, false, true, 6.8f, 6.8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(13.84f, 13.83f), end = Offset(4.51f, 6.19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.4f, 5.6f)
                arcToRelative(11.03f, 11.03f, 0f, false, false, -6.8f, 6.8f)
                arcToRelative(5f, 5f, 0f, true, true, 6.8f, -6.8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.66f to Color(0xFFFF6F47), 0.95f to Color(0x00FF6F47), center = Offset(16.8015f, 16.7994f), radius = 14.7078f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12.4f, 5.6f)
                arcToRelative(11.03f, 11.03f, 0f, false, false, -6.8f, 6.8f)
                arcToRelative(5f, 5f, 0f, true, true, 6.8f, -6.8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(5f, 21.27f), end = Offset(5.95f, 29.55f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(5.7f, 27.7f)
                lineToRelative(3f, -3f)
                lineToRelative(-1.4f, -1.4f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 1.4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(5f, 21.27f), end = Offset(5.95f, 29.55f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(27.7f, 26.3f)
                lineToRelative(-3f, -3f)
                lineToRelative(-1.4f, 1.4f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(8f, 2.67f), end = Offset(20f, 29.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(28f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFDEDEFF), start = Offset(9.04f, 3.83f), end = Offset(22.09f, 31.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(26f, 16f)
                arcToRelative(10f, 10f, 0f, true, true, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(16.8f, 10.84f), end = Offset(20.57f, 17.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _ClockAlarm32!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm32: ImageVector? = null
