package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Gift16: ImageVector
    get() {
        if (_Gift16 != null) {
            return _Gift16!!
        }
        _Gift16 = ImageVector.Builder(
            name = "Gift16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFBB45EA), 0.35f to Color(0xFF8B57ED), 1f to Color(0xFF5B2AB5), start = Offset(6.93f, 16.16f), end = Offset(6.93f, 6.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 8.5f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(9f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.2f to Color(0xFF5B2AB5), 0.76f to Color(0xFF8B57ED), 1f to Color(0xFFBB45EA), center = Offset(7.5f, 3.5f), radius = 14.1674f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB5937), 1f to Color(0xFFFFCD0F), start = Offset(7f, 5.41f), end = Offset(7f, 13.04f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 8.5f)
                verticalLineTo(14f)
                horizontalLineTo(7f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFB5937), 1f to Color(0xFFFFCD0F), start = Offset(7f, -12.14f), end = Offset(7f, 15.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 5f)
                verticalLineToRelative(4f)
                horizontalLineTo(7f)
                verticalLineTo(5f)
                horizontalLineToRelative(1f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, 1.5f, -3.32f)
                arcTo(2f, 2f, 0f, false, true, 11f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                close()
                moveTo(5f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(3f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, -1f)
                verticalLineToRelative(1f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF6F47), 1f to Color(0xFFFFCD0F), start = Offset(9.44f, 6f), end = Offset(7.4f, -2.24f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, 1.5f, -3.32f)
                arcTo(2f, 2f, 0f, false, true, 11f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                close()
                moveTo(5f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(3f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, -1f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _Gift16!!
    }

@Suppress("ObjectPropertyName")
private var _Gift16: ImageVector? = null
