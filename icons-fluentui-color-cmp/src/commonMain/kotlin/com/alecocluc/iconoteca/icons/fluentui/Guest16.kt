package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Guest16: ImageVector
    get() {
        if (_Guest16 != null) {
            return _Guest16!!
        }
        _Guest16 = ImageVector.Builder(
            name = "Guest16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 0.22f to Color(0xFF35DAF1), 1f to Color(0xFF2764E7), start = Offset(-0.33f, -2.06f), end = Offset(13.58f, 9.54f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 2.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 1f, 3f, 1.67f, 3f, 2.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-11f)
                close()
                moveTo(7f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.55f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(9.55f, 2.72f), end = Offset(14.14f, 16.7f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(13f, 2.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 1f, 3f, 1.67f, 3f, 2.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-11f)
                close()
                moveTo(7f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(12.55f, 15.57f), end = Offset(9.7f, 5.02f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(5.7f, 10f)
                curveToRelative(-0.34f, 0f, -0.7f, 0.24f, -0.73f, 0.66f)
                arcToRelative(2f, 2f, 0f, false, false, 0.46f, 1.45f)
                curveTo(5.9f, 12.65f, 6.7f, 13f, 8f, 13f)
                curveToRelative(1.3f, 0f, 2.1f, -0.35f, 2.57f, -0.89f)
                arcToRelative(2f, 2f, 0f, false, false, 0.46f, -1.45f)
                arcToRelative(0.71f, 0.71f, 0f, false, false, -0.73f, -0.66f)
                horizontalLineTo(5.7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(11f, 12.43f), end = Offset(4.66f, 0.8f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(6f, 7f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
            }
        }.build()
        return _Guest16!!
    }

@Suppress("ObjectPropertyName")
private var _Guest16: ImageVector? = null
