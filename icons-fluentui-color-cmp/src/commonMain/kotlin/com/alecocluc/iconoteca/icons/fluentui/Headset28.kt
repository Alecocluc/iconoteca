package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Headset28: ImageVector
    get() {
        if (_Headset28 != null) {
            return _Headset28!!
        }
        _Headset28 = ImageVector.Builder(
            name = "Headset28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF9CA5AD), 1f to Color(0xFF70777D), start = Offset(10.25f, 22.83f), end = Offset(8.38f, 16.77f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 20f)
                verticalLineToRelative(-1f)
                lineToRelative(1f, -1f)
                lineToRelative(1f, 1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF383B3D), 1f to Color(0xFF70777D), start = Offset(16.25f, 25.25f), end = Offset(11.17f, 22.28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 23f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(-1.43f, 2f), end = Offset(1.07f, 11.92f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 4f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, 7f)
                verticalLineToRelative(1.5f)
                lineToRelative(-1f, 1f)
                lineToRelative(-1f, -1f)
                verticalLineTo(11f)
                arcToRelative(9f, 9f, 0f, false, true, 18f, 0f)
                verticalLineToRelative(1.5f)
                lineToRelative(-1f, 1f)
                lineToRelative(-1f, -1f)
                verticalLineTo(11f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, -7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(20.38f, 11f), end = Offset(20.38f, 19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 12f)
                horizontalLineTo(5f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(20.38f, 11f), end = Offset(20.38f, 19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.5f, 12f)
                horizontalLineTo(23f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(21.5f, 12f), end = Offset(20.62f, 18.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 12f)
                verticalLineToRelative(7f)
                horizontalLineTo(5f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(21.5f, 12f), end = Offset(20.62f, 18.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21f, 12f)
                verticalLineToRelative(6.95f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2f, -2.45f)
                verticalLineTo(12f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Headset28!!
    }

@Suppress("ObjectPropertyName")
private var _Headset28: ImageVector? = null
