package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzleCubePiece28: ImageVector
    get() {
        if (_PuzzleCubePiece28 != null) {
            return _PuzzleCubePiece28!!
        }
        _PuzzleCubePiece28 = ImageVector.Builder(
            name = "PuzzleCubePiece28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(19.5f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(25f)
                close()
                moveToRelative(7.5f, 0f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-5.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(25f)
                close()
                moveToRelative(7f, -3.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 19.25f, 25f)
                horizontalLineTo(17.5f)
                verticalLineToRelative(-5.5f)
                horizontalLineTo(23f)
                verticalLineToRelative(1.75f)
                close()
                moveTo(8.5f, 18f)
                horizontalLineTo(3f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(7.5f, 0f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(23f)
                verticalLineToRelative(6f)
                close()
                moveTo(8.5f, 10.5f)
                horizontalLineTo(3f)
                verticalLineTo(8.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 5f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(5.5f)
                close()
                moveToRelative(7.5f, 0f)
                horizontalLineToRelative(-6f)
                verticalLineTo(5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(5.5f)
                close()
                moveToRelative(6.12f, -9.38f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(3f, 3f)
                curveToRelative(0.49f, 0.48f, 0.5f, 1.27f, 0f, 1.76f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.49f, 0.49f, -1.28f, 0.49f, -1.76f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(3f, -3f)
                close()
            }
        }.build()
        return _PuzzleCubePiece28!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece28: ImageVector? = null
