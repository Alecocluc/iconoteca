package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzleCubePiece16: ImageVector
    get() {
        if (_PuzzleCubePiece16 != null) {
            return _PuzzleCubePiece16!!
        }
        _PuzzleCubePiece16 = ImageVector.Builder(
            name = "PuzzleCubePiece16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineTo(10f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-7f, 5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                verticalLineToRelative(0.5f)
                close()
                moveTo(6f, 13f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-7f, -3f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(3f, 0f)
                horizontalLineToRelative(3f)
                verticalLineTo(7f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                close()
                moveTo(4.5f, 4f)
                curveTo(3.67f, 4f, 3f, 4.67f, 3f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(6f, 6f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                close()
                moveTo(12.87f, 0.47f)
                arcToRelative(1f, 1f, 0f, false, true, 1.34f, 0.07f)
                lineToRelative(1.25f, 1.25f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineTo(14.2f, 4.46f)
                arcToRelative(1f, 1f, 0f, false, true, -1.34f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-1.25f, -1.25f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineTo(12.8f, 0.54f)
                lineToRelative(0.08f, -0.07f)
                close()
                moveToRelative(-0.62f, 2.03f)
                lineToRelative(1.25f, 1.25f)
                lineToRelative(1.25f, -1.25f)
                lineToRelative(-1.25f, -1.25f)
                lineToRelative(-1.25f, 1.25f)
                close()
            }
        }.build()
        return _PuzzleCubePiece16!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece16: ImageVector? = null
