package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Guest20: ImageVector
    get() {
        if (_Guest20 != null) {
            return _Guest20!!
        }
        _Guest20 = ImageVector.Builder(
            name = "Guest20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 0.22f to Color(0xFF35DAF1), 1f to Color(0xFF2764E7), start = Offset(0f, -1.5f), end = Offset(16.02f, 12.53f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 2f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(3f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.55f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(11.86f, 3.97f), end = Offset(16.9f, 20.09f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(5.5f, 2f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(3f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(15.25f, 19.43f), end = Offset(10.97f, 5.67f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(8.3f, 15.73f)
                curveToRelative(0.44f, 0.17f, 1f, 0.27f, 1.7f, 0.27f)
                reflectiveCurveToRelative(1.26f, -0.1f, 1.7f, -0.27f)
                curveToRelative(1.8f, -0.66f, 1.8f, -2.33f, 1.8f, -2.33f)
                curveToRelative(0f, -0.77f, -0.64f, -1.4f, -1.43f, -1.4f)
                horizontalLineTo(7.93f)
                curveToRelative(-0.79f, 0f, -1.43f, 0.63f, -1.43f, 1.4f)
                curveToRelative(0f, 0f, 0f, 1.67f, 1.8f, 2.33f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(13f, 14.43f), end = Offset(6.66f, 2.8f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(10f, 11f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _Guest20!!
    }

@Suppress("ObjectPropertyName")
private var _Guest20: ImageVector? = null
