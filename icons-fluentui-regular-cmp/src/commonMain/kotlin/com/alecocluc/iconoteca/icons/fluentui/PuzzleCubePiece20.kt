package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzleCubePiece20: ImageVector
    get() {
        if (_PuzzleCubePiece20 != null) {
            return _PuzzleCubePiece20!!
        }
        _PuzzleCubePiece20 = ImageVector.Builder(
            name = "PuzzleCubePiece20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-8f, 6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(4f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-8f, -4f)
                horizontalLineToRelative(3f)
                verticalLineTo(9f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(3f)
                verticalLineTo(9f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(3f)
                verticalLineTo(9f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                close()
                moveTo(6f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2f, 3f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(7.37f, -6.53f)
                arcToRelative(1f, 1f, 0f, false, true, 1.34f, 0.07f)
                lineToRelative(1.75f, 1.75f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-1.75f, 1.75f)
                arcToRelative(1f, 1f, 0f, false, true, -1.34f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-1.75f, -1.75f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineToRelative(1.75f, -1.75f)
                lineToRelative(0.08f, -0.07f)
                close()
                moveTo(14.25f, 4f)
                lineTo(16f, 5.75f)
                lineTo(17.75f, 4f)
                lineTo(16f, 2.25f)
                lineTo(14.25f, 4f)
                close()
            }
        }.build()
        return _PuzzleCubePiece20!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece20: ImageVector? = null
