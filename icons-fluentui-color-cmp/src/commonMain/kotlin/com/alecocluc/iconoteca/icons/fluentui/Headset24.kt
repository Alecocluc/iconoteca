package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Headset24: ImageVector
    get() {
        if (_Headset24 != null) {
            return _Headset24!!
        }
        _Headset24 = ImageVector.Builder(
            name = "Headset24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF9CA5AD), 1f to Color(0xFF70777D), start = Offset(8.92f, 18.33f), end = Offset(7.82f, 14.89f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(5f, 16f)
                lineToRelative(1f, -1f)
                lineToRelative(1f, 1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF383B3D), 1f to Color(0xFF70777D), start = Offset(13.69f, 20.94f), end = Offset(9.88f, 18.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.25f, 19.25f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(0f, 2f), end = Offset(4.18f, 12.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17f, 9f)
                verticalLineToRelative(1f)
                lineToRelative(1f, 1f)
                lineToRelative(1f, -1f)
                verticalLineTo(9f)
                arcTo(7f, 7f, 0f, true, false, 5f, 9f)
                verticalLineToRelative(1f)
                lineToRelative(1f, 1f)
                lineToRelative(1f, -1f)
                verticalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(16.25f, 10f), end = Offset(16.25f, 16f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 10f)
                horizontalLineTo(7f)
                lineToRelative(-1f, 3f)
                lineToRelative(1f, 3f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(16.25f, 10f), end = Offset(16.25f, 16f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 16f)
                horizontalLineToRelative(2f)
                lineToRelative(1f, -3f)
                lineToRelative(-1f, -3f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(17.83f, 10f), end = Offset(17f, 15.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 10f)
                horizontalLineTo(5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(17.83f, 10f), end = Offset(17f, 15.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 10f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Headset24!!
    }

@Suppress("ObjectPropertyName")
private var _Headset24: ImageVector? = null
