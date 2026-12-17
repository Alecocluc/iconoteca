package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzlePiece28: ImageVector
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
                moveTo(15f, 3.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineTo(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(13f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(17f)
                horizontalLineTo(21f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                horizontalLineToRelative(0.5f)
                verticalLineTo(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(-3.5f, 2f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.25f)
                curveTo(21.99f, 6f, 23f, 7f, 23f, 8.25f)
                verticalLineToRelative(4.25f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(0.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineTo(22f)
                horizontalLineTo(9.25f)
                curveTo(8.01f, 22f, 7f, 21f, 7f, 19.75f)
                verticalLineTo(17.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                horizontalLineTo(7f)
                verticalLineTo(8.25f)
                curveTo(7f, 7.01f, 8f, 6f, 9.25f, 6f)
                horizontalLineToRelative(2.25f)
                verticalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _PuzzlePiece28!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece28: ImageVector? = null
