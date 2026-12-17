package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PuzzlePiece28: ImageVector
    get() {
        if (_PuzzlePiece28 != null) {
            return _PuzzlePiece28!!
        }
        _PuzzlePiece28 = ImageVector.Builder(
            name = "PuzzlePiece28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(6.33f, 0.67f), end = Offset(19.74f, 25.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineTo(9.25f)
                curveTo(8.01f, 6f, 7f, 7f, 7f, 8.25f)
                verticalLineTo(11f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.75f)
                curveTo(7f, 20.99f, 8f, 22f, 9.25f, 22f)
                horizontalLineTo(12f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                horizontalLineToRelative(2f)
                verticalLineTo(8.25f)
                curveTo(23f, 7.01f, 22f, 6f, 20.75f, 6f)
                horizontalLineTo(18f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(16.1f, 4.95f), end = Offset(21.71f, 28.18f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(15f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineTo(9.25f)
                curveTo(8.01f, 6f, 7f, 7f, 7f, 8.25f)
                verticalLineTo(11f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.75f)
                curveTo(7f, 20.99f, 8f, 22f, 9.25f, 22f)
                horizontalLineTo(12f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                horizontalLineToRelative(2f)
                verticalLineTo(8.25f)
                curveTo(23f, 7.01f, 22f, 6f, 20.75f, 6f)
                horizontalLineTo(18f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
        return _PuzzlePiece28!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece28: ImageVector? = null
