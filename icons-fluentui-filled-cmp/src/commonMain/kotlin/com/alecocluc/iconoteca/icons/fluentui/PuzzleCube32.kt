package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzleCube32: ImageVector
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
                moveTo(10f, 22f)
                verticalLineToRelative(7f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(22f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(10f, 0f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(9f, 0f)
                verticalLineToRelative(2.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(22f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(7f)
                close()
                moveTo(10f, 12f)
                verticalLineToRelative(8f)
                horizontalLineTo(3f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(10f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(9f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-9f, -9f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-8f)
                verticalLineTo(3f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(4.5f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-7f)
                verticalLineTo(3f)
                horizontalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _PuzzleCube32!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCube32: ImageVector? = null
