package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PuzzlePiece48: ImageVector
    get() {
        if (_PuzzlePiece48 != null) {
            return _PuzzlePiece48!!
        }
        _PuzzlePiece48 = ImageVector.Builder(
            name = "PuzzlePiece48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(10.67f, 1.78f), end = Offset(32.77f, 43.52f), tileMode = TileMode.Clamp),
            ) {
                moveTo(25f, 4f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-5.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 11f, 13.75f)
                verticalLineTo(19f)
                horizontalLineToRelative(-1f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(5.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 14.75f, 38f)
                horizontalLineTo(20f)
                verticalLineToRelative(1f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(5.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 39f, 34.25f)
                verticalLineTo(28f)
                horizontalLineToRelative(-3f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-6.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 35.25f, 10f)
                horizontalLineTo(30f)
                verticalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(27.26f, 8.91f), end = Offset(36.45f, 47.72f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(25f, 4f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-5.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 11f, 13.75f)
                verticalLineTo(19f)
                horizontalLineToRelative(-1f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(5.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 14.75f, 38f)
                horizontalLineTo(20f)
                verticalLineToRelative(1f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(5.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 39f, 34.25f)
                verticalLineTo(28f)
                horizontalLineToRelative(-3f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-6.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 35.25f, 10f)
                horizontalLineTo(30f)
                verticalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
            }
        }.build()
        return _PuzzlePiece48!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece48: ImageVector? = null
