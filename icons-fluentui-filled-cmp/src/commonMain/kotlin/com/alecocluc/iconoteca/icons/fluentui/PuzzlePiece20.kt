package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzlePiece20: ImageVector
    get() {
        if (_PuzzlePiece20 != null) {
            return _PuzzlePiece20!!
        }
        _PuzzlePiece20 = ImageVector.Builder(
            name = "PuzzlePiece20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineTo(6.5f)
                curveTo(5.67f, 4f, 5f, 4.67f, 5f, 5.5f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                horizontalLineToRelative(1f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _PuzzlePiece20!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece20: ImageVector? = null
