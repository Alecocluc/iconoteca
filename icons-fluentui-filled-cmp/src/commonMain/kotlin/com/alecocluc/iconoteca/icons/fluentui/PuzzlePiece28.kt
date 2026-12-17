package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzlePiece28: ImageVector
    get() {
        if (_PuzzlePiece28 != null) {
            return _PuzzlePiece28!!
        }
        _PuzzlePiece28 = ImageVector.Builder(
            name = "PuzzlePiece28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineTo(9.25f)
                curveTo(8.01f, 6f, 7f, 7f, 7f, 8.25f)
                verticalLineTo(11f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.75f)
                curveTo(7f, 20.99f, 8f, 22f, 9.25f, 22f)
                horizontalLineTo(12f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                horizontalLineToRelative(2f)
                verticalLineTo(8.25f)
                curveTo(23f, 7.01f, 22f, 6f, 20.75f, 6f)
                horizontalLineTo(18f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
        return _PuzzlePiece28!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece28: ImageVector? = null
