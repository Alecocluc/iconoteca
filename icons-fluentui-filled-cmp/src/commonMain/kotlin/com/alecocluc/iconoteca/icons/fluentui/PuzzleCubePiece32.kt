package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzleCubePiece32: ImageVector
    get() {
        if (_PuzzleCubePiece32 != null) {
            return _PuzzleCubePiece32!!
        }
        _PuzzleCubePiece32 = ImageVector.Builder(
            name = "PuzzleCubePiece32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 29f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(23f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(9f, 0f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(8f, -4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(20f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(9f, 21f)
                horizontalLineTo(3f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(9f, 0f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(7f)
                close()
                moveTo(9f, 12f)
                horizontalLineTo(3f)
                verticalLineToRelative(-1.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 6f)
                horizontalLineTo(9f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(9f, 0f)
                horizontalLineToRelative(-7f)
                verticalLineTo(6f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(6.94f, -10.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.13f, 0f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.13f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(3.5f, -3.5f)
                close()
            }
        }.build()
        return _PuzzleCubePiece32!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece32: ImageVector? = null
