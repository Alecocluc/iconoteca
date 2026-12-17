package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzleCubePiece28: ImageVector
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
                moveTo(17f, 11f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 19.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(8.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 5f)
                horizontalLineTo(17f)
                verticalLineToRelative(6f)
                close()
                moveTo(4.5f, 21.25f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(9f)
                verticalLineTo(19f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(2.25f)
                close()
                moveToRelative(6f, 2.25f)
                horizontalLineToRelative(5f)
                verticalLineTo(19f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(4.5f)
                close()
                moveToRelative(6.5f, 0f)
                horizontalLineToRelative(2.25f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(19f)
                horizontalLineTo(17f)
                verticalLineToRelative(4.5f)
                close()
                moveToRelative(-12.5f, -6f)
                horizontalLineTo(9f)
                verticalLineToRelative(-5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(6.5f, 0f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(17f)
                verticalLineToRelative(5f)
                close()
                moveTo(6.75f, 6.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineTo(11f)
                horizontalLineTo(9f)
                verticalLineTo(6.5f)
                horizontalLineTo(6.75f)
                close()
                moveTo(10.5f, 11f)
                horizontalLineToRelative(5f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(11f)
                close()
                moveToRelative(11.62f, -9.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(3f, 3f)
                curveToRelative(0.49f, 0.48f, 0.5f, 1.27f, 0f, 1.76f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.49f, 0.49f, -1.28f, 0.49f, -1.76f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(3f, -3f)
                close()
                moveTo(20.35f, 5f)
                lineTo(23f, 7.64f)
                lineTo(25.64f, 5f)
                lineTo(23f, 2.35f)
                lineTo(20.35f, 5f)
                close()
            }
        }.build()
        return _PuzzleCubePiece28!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece28: ImageVector? = null
