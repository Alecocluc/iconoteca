package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzleCube32: ImageVector
    get() {
        if (_PuzzleCube32 != null) {
            return _PuzzleCube32!!
        }
        _PuzzleCube32 = ImageVector.Builder(
            name = "PuzzleCube32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(20f)
                lineToRelative(-8f, -0.01f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(8f)
                verticalLineTo(3f)
                horizontalLineToRelative(13.5f)
                close()
                moveTo(21f, 21f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(21f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-8f, 0f)
                verticalLineToRelative(5.99f)
                horizontalLineToRelative(6f)
                verticalLineTo(21f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-8f, 0f)
                verticalLineToRelative(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                lineToRelative(3.5f, -0.01f)
                verticalLineTo(21f)
                horizontalLineTo(5f)
                close()
                moveToRelative(0f, -8f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineTo(5f)
                close()
                moveToRelative(8f, 0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(8f, 0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-8f, -8f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineTo(5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(8f, 0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineTo(21f)
                close()
            }
        }.build()
        return _PuzzleCube32!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCube32: ImageVector? = null
