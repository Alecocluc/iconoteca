package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Trophy20: ImageVector
    get() {
        if (_Trophy20 != null) {
            return _Trophy20!!
        }
        _Trophy20 = ImageVector.Builder(
            name = "Trophy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.17f to Color(0xFFEB4824), 0.56f to Color(0xFCFF921F), 0.85f to Color(0xFFEB4824), start = Offset(9f, 12.5f), end = Offset(13f, 18f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 15.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.18f to Color(0xFFFFCD0F), 1f to Color(0xFFFF6F47), start = Offset(31f, 27f), end = Offset(26.91f, 10.07f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 15f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(17f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(7.5f, 6.5f), end = Offset(1.5f, 6.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 5.5f)
                curveTo(3f, 4.67f, 3.67f, 4f, 4.5f, 4f)
                horizontalLineToRelative(3f)
                curveTo(8.33f, 4f, 9f, 4.67f, 9f, 5.5f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                verticalLineTo(5.5f)
                close()
                moveTo(4.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFEB4824), 1f to Color(0xFCFFCD0F), start = Offset(13f, 6.5f), end = Offset(18.5f, 6.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 5.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(1.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), center = Offset(14.5057f, 13.0072f), radius = 13.1244f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Trophy20!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy20: ImageVector? = null
