package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzleCubePiece16: ImageVector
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
                moveTo(5f, 14f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineTo(6f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, -2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(0.5f)
                close()
                moveTo(5f, 10f)
                horizontalLineTo(2f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineTo(6f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(-3f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
                moveTo(5f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineTo(5f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineTo(6f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
                moveTo(12.37f, 0.97f)
                arcToRelative(1f, 1f, 0f, false, true, 1.34f, 0.07f)
                lineToRelative(1.25f, 1.25f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineTo(13.7f, 4.96f)
                arcToRelative(1f, 1f, 0f, false, true, -1.34f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-1.25f, -1.25f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineToRelative(1.25f, -1.25f)
                lineToRelative(0.08f, -0.07f)
                close()
            }
        }.build()
        return _PuzzleCubePiece16!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece16: ImageVector? = null
