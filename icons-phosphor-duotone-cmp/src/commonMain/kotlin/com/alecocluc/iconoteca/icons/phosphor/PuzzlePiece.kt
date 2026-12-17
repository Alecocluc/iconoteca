package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PuzzlePiece: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(204f, 168f)
                arcToRelative(28f, 28f, 0f, false, false, 12f, -2.69f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(165.31f)
                arcToRelative(28f, 28f, 0f, true, true, 0f, -50.62f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(46.69f)
                arcToRelative(28f, 28f, 0f, true, true, 50.61f, 0f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(42.69f)
                arcTo(28f, 28f, 0f, true, false, 204f, 168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.27f, 158.54f)
                arcToRelative(8f, 8f, 0f, false, false, -7.7f, -0.46f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -36.16f)
                arcTo(8f, 8f, 0f, false, false, 224f, 114.69f)
                verticalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(171.78f)
                arcToRelative(35.36f, 35.36f, 0f, false, false, 0.22f, -4f)
                arcToRelative(36.15f, 36.15f, 0f, false, false, -11.36f, -26.25f)
                arcToRelative(36f, 36f, 0f, false, false, -60.55f, 23.63f)
                arcToRelative(36.56f, 36.56f, 0f, false, false, 0.14f, 6.62f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 48f, 72f)
                verticalLineToRelative(32.22f)
                arcToRelative(35.36f, 35.36f, 0f, false, false, -4f, -0.22f)
                arcToRelative(36.12f, 36.12f, 0f, false, false, -26.24f, 11.36f)
                arcToRelative(35.7f, 35.7f, 0f, false, false, -9.69f, 27f)
                arcToRelative(36.08f, 36.08f, 0f, false, false, 33.31f, 33.6f)
                arcToRelative(36.56f, 36.56f, 0f, false, false, 6.62f, -0.14f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(165.31f)
                arcTo(8f, 8f, 0f, false, false, 220.27f, 158.54f)
                close()
                moveTo(208f, 208f)
                horizontalLineTo(64f)
                verticalLineTo(165.31f)
                arcToRelative(8f, 8f, 0f, false, false, -11.43f, -7.23f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -36.16f)
                arcTo(8f, 8f, 0f, false, false, 64f, 114.69f)
                verticalLineTo(72f)
                horizontalLineToRelative(46.69f)
                arcToRelative(8f, 8f, 0f, false, false, 7.23f, -11.43f)
                arcToRelative(20f, 20f, 0f, true, true, 36.16f, 0f)
                arcTo(8f, 8f, 0f, false, false, 161.31f, 72f)
                horizontalLineTo(208f)
                verticalLineToRelative(32.23f)
                arcToRelative(35.68f, 35.68f, 0f, false, false, -6.62f, -0.14f)
                arcTo(36f, 36f, 0f, false, false, 204f, 176f)
                arcToRelative(35.36f, 35.36f, 0f, false, false, 4f, -0.22f)
                close()
            }
        }.build()
        return _PuzzlePiece!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece: ImageVector? = null
