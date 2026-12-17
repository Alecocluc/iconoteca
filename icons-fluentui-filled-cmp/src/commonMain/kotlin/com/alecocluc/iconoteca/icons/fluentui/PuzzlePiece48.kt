package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzlePiece48: ImageVector
    get() {
        if (_PuzzlePiece48 != null) {
            return _PuzzlePiece48!!
        }
        _PuzzlePiece48 = ImageVector.Builder(
            name = "PuzzlePiece48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 4f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-5.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 11f, 13.75f)
                verticalLineTo(19f)
                horizontalLineToRelative(-1f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(5.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 14.75f, 38f)
                horizontalLineTo(20f)
                verticalLineToRelative(1f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(5.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 39f, 34.25f)
                verticalLineTo(28f)
                horizontalLineToRelative(-3f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-6.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 35.25f, 10f)
                horizontalLineTo(30f)
                verticalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
            }
        }.build()
        return _PuzzlePiece48!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece48: ImageVector? = null
