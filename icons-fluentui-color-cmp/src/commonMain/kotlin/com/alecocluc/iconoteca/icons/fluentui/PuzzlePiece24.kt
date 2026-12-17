package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PuzzlePiece24: ImageVector
    get() {
        if (_PuzzlePiece24 != null) {
            return _PuzzlePiece24!!
        }
        _PuzzlePiece24 = ImageVector.Builder(
            name = "PuzzlePiece24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(5.83f, 0.89f), end = Offset(16.88f, 21.76f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 2f)
                curveToRelative(1.36f, 0f, 2.47f, 1.1f, 2.47f, 2.47f)
                verticalLineTo(5f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(-1.53f)
                arcToRelative(2.47f, 2.47f, 0f, false, false, -2.46f, 2.3f)
                lineToRelative(-0.01f, 0.17f)
                verticalLineToRelative(0.06f)
                curveToRelative(0f, 1.31f, 1.02f, 2.38f, 2.3f, 2.46f)
                lineToRelative(0.17f, 0.01f)
                horizontalLineTo(20f)
                verticalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3.53f)
                verticalLineToRelative(0.53f)
                arcToRelative(2.47f, 2.47f, 0f, true, true, -4.94f, 0f)
                verticalLineTo(19f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-3.53f)
                horizontalLineToRelative(-0.53f)
                arcToRelative(2.47f, 2.47f, 0f, false, true, 0f, -4.94f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3.53f)
                verticalLineToRelative(-0.53f)
                curveTo(10.53f, 3.11f, 11.63f, 2f, 13f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(14.13f, 4.46f), end = Offset(18.73f, 23.86f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(13f, 2f)
                curveToRelative(1.36f, 0f, 2.47f, 1.1f, 2.47f, 2.47f)
                verticalLineTo(5f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(-1.53f)
                arcToRelative(2.47f, 2.47f, 0f, false, false, -2.46f, 2.3f)
                lineToRelative(-0.01f, 0.17f)
                verticalLineToRelative(0.06f)
                curveToRelative(0f, 1.31f, 1.02f, 2.38f, 2.3f, 2.46f)
                lineToRelative(0.17f, 0.01f)
                horizontalLineTo(20f)
                verticalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3.53f)
                verticalLineToRelative(0.53f)
                arcToRelative(2.47f, 2.47f, 0f, true, true, -4.94f, 0f)
                verticalLineTo(19f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-3.53f)
                horizontalLineToRelative(-0.53f)
                arcToRelative(2.47f, 2.47f, 0f, false, true, 0f, -4.94f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3.53f)
                verticalLineToRelative(-0.53f)
                curveTo(10.53f, 3.11f, 11.63f, 2f, 13f, 2f)
                close()
            }
        }.build()
        return _PuzzlePiece24!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece24: ImageVector? = null
