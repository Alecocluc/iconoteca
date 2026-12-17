package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzleCube20: ImageVector
    get() {
        if (_PuzzleCube20 != null) {
            return _PuzzleCube20!!
        }
        _PuzzleCube20 = ImageVector.Builder(
            name = "PuzzleCube20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                verticalLineTo(3f)
                horizontalLineToRelative(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                close()
                moveTo(8f, 4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                close()
                moveToRelative(5f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(13f)
                close()
                moveToRelative(3f, 4f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                close()
                moveToRelative(0f, 5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(13f)
                close()
                moveToRelative(-4f, 3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-5f, 0f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(7f)
                close()
                moveToRelative(-3f, -4f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                horizontalLineTo(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(8f, -4f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _PuzzleCube20!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCube20: ImageVector? = null
