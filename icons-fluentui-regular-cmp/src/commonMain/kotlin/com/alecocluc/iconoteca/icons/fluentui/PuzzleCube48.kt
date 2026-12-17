package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzleCube48: ImageVector
    get() {
        if (_PuzzleCube48 != null) {
            return _PuzzleCube48!!
        }
        _PuzzleCube48 = ImageVector.Builder(
            name = "PuzzleCube48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 17f)
                verticalLineToRelative(18.75f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineTo(17f)
                verticalLineToRelative(11f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2.5f, 11.5f)
                verticalLineToRelative(-9f)
                horizontalLineTo(17f)
                verticalLineToRelative(9f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(0f, 7.25f)
                verticalLineTo(31f)
                horizontalLineTo(17f)
                verticalLineToRelative(8.5f)
                horizontalLineToRelative(-4.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                close()
                moveToRelative(20f, 3.75f)
                horizontalLineToRelative(-9f)
                verticalLineTo(31f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(8.5f)
                close()
                moveToRelative(7.25f, 0f)
                horizontalLineTo(31f)
                verticalLineTo(31f)
                horizontalLineToRelative(8.5f)
                verticalLineToRelative(4.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                close()
                moveToRelative(3.75f, -20f)
                verticalLineToRelative(9f)
                horizontalLineTo(31f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(8.5f)
                close()
                moveToRelative(0f, -7.25f)
                verticalLineTo(17f)
                horizontalLineTo(31f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(4.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                close()
                moveToRelative(-20f, -3.75f)
                horizontalLineToRelative(9f)
                verticalLineTo(17f)
                horizontalLineToRelative(-9f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(9f, 11f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _PuzzleCube48!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCube48: ImageVector? = null
