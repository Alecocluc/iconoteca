package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzlePiece32: ImageVector
    get() {
        if (_PuzzlePiece32 != null) {
            return _PuzzlePiece32!!
        }
        _PuzzlePiece32 = ImageVector.Builder(
            name = "PuzzlePiece32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineTo(9.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 7f, 8.75f)
                verticalLineTo(13f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9.75f, 26f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 27f, 23.25f)
                verticalLineTo(19f)
                horizontalLineToRelative(-2f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                horizontalLineToRelative(2f)
                verticalLineTo(8.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 24.25f, 6f)
                horizontalLineTo(20f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
        return _PuzzlePiece32!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece32: ImageVector? = null
