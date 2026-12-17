package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzlePiece20: ImageVector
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
                moveTo(11f, 3f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineTo(5f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3.25f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.25f)
                verticalLineToRelative(0.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2.25f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                horizontalLineTo(16f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3.25f)
                verticalLineToRelative(-0.75f)
                curveTo(12.25f, 3.56f, 11.69f, 3f, 11f, 3f)
                close()
                moveTo(8.76f, 4f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.48f, 0f)
                horizontalLineToRelative(2.26f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3.25f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2.26f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.48f, 0f)
                horizontalLineTo(6.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 14.5f)
                verticalLineToRelative(-2.26f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.48f)
                verticalLineTo(5.5f)
                curveTo(5f, 4.67f, 5.67f, 4f, 6.5f, 4f)
                horizontalLineToRelative(2.26f)
                close()
            }
        }.build()
        return _PuzzlePiece20!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece20: ImageVector? = null
