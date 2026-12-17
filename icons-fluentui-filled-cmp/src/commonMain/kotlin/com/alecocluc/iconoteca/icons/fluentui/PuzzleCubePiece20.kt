package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzleCubePiece20: ImageVector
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
                moveTo(7f, 17f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(5f, -3f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-9f, -2f)
                horizontalLineTo(3f)
                verticalLineTo(9f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineTo(8f)
                verticalLineTo(9f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineTo(9f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                close()
                moveTo(7f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(4.37f, -6.53f)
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
            }
        }.build()
        return _PuzzleCubePiece20!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece20: ImageVector? = null
