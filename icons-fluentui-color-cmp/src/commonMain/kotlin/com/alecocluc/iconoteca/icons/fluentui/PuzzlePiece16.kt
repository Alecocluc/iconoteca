package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PuzzlePiece16: ImageVector
    get() {
        if (_PuzzlePiece16 != null) {
            return _PuzzlePiece16!!
        }
        _PuzzlePiece16 = ImageVector.Builder(
            name = "PuzzlePiece16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(4f, 0.22f), end = Offset(11.7f, 14.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 3f, 4f, 3.67f, 4f, 4.5f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(9.86f, 2.72f), end = Offset(13.05f, 16.31f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(9f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 3f, 4f, 3.67f, 4f, 4.5f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _PuzzlePiece16!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece16: ImageVector? = null
