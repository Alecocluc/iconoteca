package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PuzzlePiece: ImageVector
    get() {
        if (_PuzzlePiece != null) {
            return _PuzzlePiece!!
        }
        _PuzzlePiece = ImageVector.Builder(
            name = "PuzzlePiece",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218.14f, 161.93f)
                arcToRelative(4f, 4f, 0f, false, false, -3.86f, -0.24f)
                arcToRelative(24f, 24f, 0f, false, true, -34.23f, -23.25f)
                arcToRelative(24f, 24f, 0f, false, true, 34.23f, -20.13f)
                arcTo(4f, 4f, 0f, false, false, 220f, 114.7f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(167f)
                arcToRelative(32f, 32f, 0f, true, false, -62.91f, -10.33f)
                arcTo(32.57f, 32.57f, 0f, false, false, 105f, 60f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 72f)
                verticalLineToRelative(37f)
                arcToRelative(32f, 32f, 0f, true, false, -10.33f, 62.91f)
                arcTo(32.28f, 32.28f, 0f, false, false, 52f, 171f)
                verticalLineToRelative(37f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(165.31f)
                arcTo(4f, 4f, 0f, false, false, 218.14f, 161.93f)
                close()
                moveTo(212f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(165.31f)
                arcToRelative(4f, 4f, 0f, false, false, -1.86f, -3.38f)
                arcToRelative(4f, 4f, 0f, false, false, -3.85f, -0.24f)
                arcToRelative(24f, 24f, 0f, false, true, -34.24f, -20.13f)
                arcToRelative(24f, 24f, 0f, false, true, 34.24f, -23.25f)
                arcTo(4f, 4f, 0f, false, false, 60f, 114.7f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(46.69f)
                arcToRelative(4f, 4f, 0f, false, false, 3.62f, -5.71f)
                arcToRelative(24f, 24f, 0f, false, true, 20.13f, -34.24f)
                arcToRelative(24f, 24f, 0f, false, true, 23.25f, 34.24f)
                arcTo(4f, 4f, 0f, false, false, 161.31f, 68f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(37f)
                arcToRelative(32.57f, 32.57f, 0f, false, false, -10.33f, -0.94f)
                arcTo(32f, 32f, 0f, true, false, 212f, 171f)
                close()
            }
        }.build()
        return _PuzzlePiece!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece: ImageVector? = null
