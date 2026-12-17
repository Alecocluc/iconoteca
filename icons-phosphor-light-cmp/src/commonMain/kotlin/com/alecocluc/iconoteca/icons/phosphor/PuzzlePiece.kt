package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PuzzlePiece: ImageVector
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
                moveTo(219.21f, 160.24f)
                arcToRelative(6f, 6f, 0f, false, false, -5.78f, -0.35f)
                arcToRelative(22f, 22f, 0f, true, true, -11.05f, -41.83f)
                arcToRelative(22.15f, 22.15f, 0f, false, true, 11.05f, 2.06f)
                arcTo(6f, 6f, 0f, false, false, 222f, 114.7f)
                verticalLineTo(72f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(169.48f)
                arcToRelative(35f, 35f, 0f, false, false, 0.52f, -6f)
                arcToRelative(34.1f, 34.1f, 0f, false, false, -10.73f, -24.78f)
                arcToRelative(33.64f, 33.64f, 0f, false, false, -25.45f, -9.15f)
                arcTo(34f, 34f, 0f, false, false, 102.54f, 58f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 50f, 72f)
                verticalLineToRelative(34.53f)
                arcToRelative(34f, 34f, 0f, false, false, -30.79f, 10.2f)
                arcToRelative(34f, 34f, 0f, false, false, 22.31f, 57.18f)
                arcToRelative(34.34f, 34.34f, 0f, false, false, 8.48f, -0.44f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(165.31f)
                arcTo(6f, 6f, 0f, false, false, 219.21f, 160.24f)
                close()
                moveTo(210f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(165.31f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                arcToRelative(5.92f, 5.92f, 0f, false, false, -2.57f, 0.58f)
                arcToRelative(22f, 22f, 0f, false, true, -31.38f, -18.46f)
                arcToRelative(22f, 22f, 0f, false, true, 31.38f, -21.31f)
                arcTo(6f, 6f, 0f, false, false, 62f, 114.7f)
                verticalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(46.69f)
                arcToRelative(6f, 6f, 0f, false, false, 5.42f, -8.57f)
                arcToRelative(22.25f, 22.25f, 0f, false, true, -2f, -11f)
                arcToRelative(22f, 22f, 0f, true, true, 41.83f, 11f)
                arcTo(6f, 6f, 0f, false, false, 161.3f, 70f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(34.54f)
                arcToRelative(34f, 34f, 0f, false, false, -39.93f, 31.28f)
                arcToRelative(33.71f, 33.71f, 0f, false, false, 9.14f, 25.45f)
                arcTo(34.15f, 34.15f, 0f, false, false, 210f, 173.48f)
                close()
            }
        }.build()
        return _PuzzlePiece!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece: ImageVector? = null
