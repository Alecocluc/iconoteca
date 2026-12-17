package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ClockAlarm20: ImageVector
    get() {
        if (_ClockAlarm20 != null) {
            return _ClockAlarm20!!
        }
        _ClockAlarm20 = ImageVector.Builder(
            name = "ClockAlarm20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(18.01f, 8.14f), end = Offset(12.17f, 3.37f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.23f, 8.14f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, -4.37f, -4.37f)
                arcToRelative(6.51f, 6.51f, 0f, false, true, 4.37f, 4.37f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.64f to Color(0xFFFF6F47), 0.94f to Color(0x00FF6F47), center = Offset(10f, 10f), radius = 9.1924f, tileMode = TileMode.Clamp),
            ) {
                moveTo(16.23f, 8.14f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, -4.37f, -4.37f)
                arcToRelative(6.51f, 6.51f, 0f, false, true, 4.37f, 4.37f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(8.15f, 8.14f), end = Offset(2.32f, 3.37f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.14f, 3.77f)
                arcToRelative(6.51f, 6.51f, 0f, false, false, -4.37f, 4.37f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 4.37f, -4.37f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.66f to Color(0xFFFF6F47), 0.95f to Color(0x00FF6F47), center = Offset(10f, 10f), radius = 9.1924f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8.14f, 3.77f)
                arcToRelative(6.51f, 6.51f, 0f, false, false, -4.37f, 4.37f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 4.37f, -4.37f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(3f, 12.92f), end = Offset(3.55f, 17.95f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(3.85f, 16.85f)
                lineToRelative(2f, -2f)
                lineToRelative(-0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(3f, 12.92f), end = Offset(3.55f, 17.95f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(16.85f, 16.15f)
                lineToRelative(-2f, -2f)
                lineToRelative(-0.7f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(5.33f, 2.22f), end = Offset(12.33f, 17.78f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFDEDEFF), start = Offset(6f, 3f), end = Offset(13.5f, 19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.75f, 10f)
                arcToRelative(5.75f, 5.75f, 0f, true, true, -11.5f, 0f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 11.5f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(10f, 6.28f), end = Offset(12.36f, 10.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ClockAlarm20!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm20: ImageVector? = null
