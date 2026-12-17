package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzleCubePiece32: ImageVector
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
                moveTo(19f, 13f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(11.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-14f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-14f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 6f)
                horizontalLineTo(19f)
                verticalLineToRelative(7f)
                close()
                moveTo(5f, 24.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineTo(10f)
                verticalLineToRelative(-5f)
                horizontalLineTo(5f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(7f, 2.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(22f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveTo(5f, 20f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveTo(7.5f, 8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 10.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(5f)
                verticalLineTo(8f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(4.5f, 5f)
                horizontalLineToRelative(5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveTo(24.94f, 1.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.13f, 0f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.13f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(3.5f, -3.5f)
                close()
                moveTo(23.21f, 6f)
                lineToRelative(2.8f, 2.8f)
                lineTo(28.8f, 6f)
                lineTo(26f, 3.2f)
                lineTo(23.21f, 6f)
                close()
            }
        }.build()
        return _PuzzleCubePiece32!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece32: ImageVector? = null
