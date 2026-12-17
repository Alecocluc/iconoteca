package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Guest48: ImageVector
    get() {
        if (_Guest48 != null) {
            return _Guest48!!
        }
        _Guest48 = ImageVector.Builder(
            name = "Guest48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 0.22f to Color(0xFF35DAF1), 1f to Color(0xFF2764E7), start = Offset(-2.67f, -4.75f), end = Offset(37.64f, 32.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(35.75f, 4f)
                curveTo(38.1f, 4f, 40f, 5.9f, 40f, 8.25f)
                verticalLineToRelative(31.5f)
                curveTo(40f, 42.1f, 38.1f, 44f, 35.75f, 44f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 39.75f)
                verticalLineTo(8.25f)
                curveTo(8f, 5.9f, 9.9f, 4f, 12.25f, 4f)
                horizontalLineToRelative(23.5f)
                close()
                moveToRelative(-14.5f, 5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-5.5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.55f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(28.95f, 8.91f), end = Offset(40.9f, 49.66f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(35.75f, 4f)
                curveTo(38.1f, 4f, 40f, 5.9f, 40f, 8.25f)
                verticalLineToRelative(31.5f)
                curveTo(40f, 42.1f, 38.1f, 44f, 35.75f, 44f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 39.75f)
                verticalLineTo(8.25f)
                curveTo(8f, 5.9f, 9.9f, 4f, 12.25f, 4f)
                horizontalLineToRelative(23.5f)
                close()
                moveToRelative(-14.5f, 5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-5.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(39.01f, 48.43f), end = Offset(27.59f, 10.35f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(17.8f, 28f)
                arcToRelative(3.8f, 3.8f, 0f, false, false, -3.8f, 3.8f)
                curveToRelative(0f, 2.4f, 1.2f, 4.27f, 3.07f, 5.48f)
                curveTo(18.9f, 38.45f, 21.35f, 39f, 24f, 39f)
                curveToRelative(2.65f, 0f, 5.1f, -0.55f, 6.93f, -1.72f)
                arcTo(6.33f, 6.33f, 0f, false, false, 34f, 31.8f)
                curveToRelative(0f, -2.1f, -1.7f, -3.8f, -3.8f, -3.8f)
                horizontalLineTo(17.8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(32.25f, 35.43f), end = Offset(14.81f, 3.44f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(18.5f, 20.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
            }
        }.build()
        return _Guest48!!
    }

@Suppress("ObjectPropertyName")
private var _Guest48: ImageVector? = null
