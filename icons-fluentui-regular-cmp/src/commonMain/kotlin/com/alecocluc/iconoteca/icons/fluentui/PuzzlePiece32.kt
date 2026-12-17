package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzlePiece32: ImageVector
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
                moveTo(17f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineTo(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(14f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(15f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(20f)
                horizontalLineToRelative(-1f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(1f)
                verticalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(19f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(-4f, 2f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                horizontalLineToRelative(3.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 27f, 8.75f)
                verticalLineTo(14f)
                horizontalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(5.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 24.25f, 26f)
                horizontalLineTo(21f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                horizontalLineTo(9.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7f, 23.25f)
                verticalLineTo(20f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                verticalLineTo(8.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 9.75f, 6f)
                horizontalLineTo(13f)
                close()
            }
        }.build()
        return _PuzzlePiece32!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece32: ImageVector? = null
