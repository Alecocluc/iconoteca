package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Headset20: ImageVector
    get() {
        if (_Headset20 != null) {
            return _Headset20!!
        }
        _Headset20 = ImageVector.Builder(
            name = "Headset20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF9CA5AD), 1f to Color(0xFF70777D), start = Offset(6.92f, 16.17f), end = Offset(5.29f, 12.07f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 12f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF383B3D), 1f to Color(0xFF70777D), start = Offset(11.5f, 17.5f), end = Offset(8.11f, 15.52f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 16f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB9C0C7), 1f to Color(0xFF70777D), start = Offset(0.25f, 3.1f), end = Offset(3.81f, 11.08f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(14f, 8f)
                lineToRelative(1f, 1f)
                lineToRelative(1f, -1f)
                arcTo(6f, 6f, 0f, false, false, 4f, 8f)
                lineToRelative(1f, 1f)
                lineToRelative(1f, -1f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(13.54f, 8f), end = Offset(13.54f, 13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 8f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                lineToRelative(-1f, -2.5f)
                lineTo(6f, 8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(13.54f, 8f), end = Offset(13.54f, 13f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(15f, 12f)
                lineToRelative(-1f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1f)
                lineToRelative(1f, 1f)
                verticalLineToRelative(3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(15f, 8f), end = Offset(14.33f, 12.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 8f)
                horizontalLineTo(4f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF2052CB), start = Offset(15f, 8f), end = Offset(14.33f, 12.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _Headset20!!
    }

@Suppress("ObjectPropertyName")
private var _Headset20: ImageVector? = null
