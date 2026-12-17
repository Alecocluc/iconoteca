package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ClockAlarm48: ImageVector
    get() {
        if (_ClockAlarm48 != null) {
            return _ClockAlarm48!!
        }
        _ClockAlarm48 = ImageVector.Builder(
            name = "ClockAlarm48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(45.7f, 19.12f), end = Offset(31.34f, 7.37f), tileMode = TileMode.Clamp),
            ) {
                moveTo(40.2f, 18.81f)
                arcToRelative(8f, 8f, 0f, true, false, -11.01f, -11f)
                arcToRelative(17.04f, 17.04f, 0f, false, true, 11f, 11f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.64f to Color(0xFFFF6F47), 0.94f to Color(0x00FF6F47), center = Offset(25.9871f, 23.6984f), radius = 22.6274f, tileMode = TileMode.Clamp),
            ) {
                moveTo(40.2f, 18.81f)
                arcToRelative(8f, 8f, 0f, true, false, -11.01f, -11f)
                arcToRelative(17.04f, 17.04f, 0f, false, true, 11f, 11f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(20.68f, 20.66f), end = Offset(6.32f, 8.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18.81f, 7.8f)
                arcToRelative(17.04f, 17.04f, 0f, false, false, -11f, 11.01f)
                arcToRelative(8f, 8f, 0f, true, true, 11f, -11f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.66f to Color(0xFFFF6F47), 0.95f to Color(0x00FF6F47), center = Offset(25.2293f, 25.2303f), radius = 22.6274f, tileMode = TileMode.Clamp),
            ) {
                moveTo(18.81f, 7.8f)
                arcToRelative(17.04f, 17.04f, 0f, false, false, -11f, 11.01f)
                arcToRelative(8f, 8f, 0f, true, true, 11f, -11f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(7.51f, 32.09f), end = Offset(8.92f, 44.5f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(41.63f, 39.87f)
                lineToRelative(-4.75f, -4.75f)
                lineToRelative(-1.76f, 1.76f)
                lineToRelative(4.75f, 4.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFCAD2D9), 1f to Color(0xFF70777D), start = Offset(7.51f, 32.09f), end = Offset(8.92f, 44.5f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(8.13f, 41.63f)
                lineToRelative(4.75f, -4.75f)
                lineToRelative(-1.76f, -1.76f)
                lineToRelative(-4.75f, 4.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(12f, 4f), end = Offset(30f, 44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(42f, 24f)
                arcToRelative(18f, 18f, 0f, true, true, -36f, 0f)
                arcToRelative(18f, 18f, 0f, false, true, 36f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFDEDEFF), start = Offset(13.22f, 5.13f), end = Offset(33.43f, 48.26f), tileMode = TileMode.Clamp),
            ) {
                moveTo(39.5f, 24f)
                arcToRelative(15.5f, 15.5f, 0f, true, true, -31f, 0f)
                arcToRelative(15.5f, 15.5f, 0f, false, true, 31f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(25.52f, 15.82f), end = Offset(31.32f, 25.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22.75f, 13f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(24f)
                horizontalLineToRelative(6.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _ClockAlarm48!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm48: ImageVector? = null
