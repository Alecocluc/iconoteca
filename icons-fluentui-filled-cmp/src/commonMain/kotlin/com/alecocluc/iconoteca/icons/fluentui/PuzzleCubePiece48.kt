package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzleCubePiece48: ImageVector
    get() {
        if (_PuzzleCubePiece48 != null) {
            return _PuzzleCubePiece48!!
        }
        _PuzzleCubePiece48 = ImageVector.Builder(
            name = "PuzzleCubePiece48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 42f)
                horizontalLineToRelative(-2.75f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineTo(33f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(11.5f, 0f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(9f)
                close()
                moveTo(38f, 35.75f)
                curveTo(38f, 39.2f, 35.2f, 42f, 31.75f, 42f)
                horizontalLineTo(29f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(2.75f)
                close()
                moveTo(15f, 30.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(11.5f, 0f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(11.5f, 0f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(9f)
                close()
                moveTo(15f, 19f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2.75f)
                curveTo(6f, 12.8f, 8.8f, 10f, 12.25f, 10f)
                horizontalLineTo(15f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(11.5f, 0f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(9f)
                close()
                moveTo(36.76f, 3.51f)
                curveToRelative(0.69f, -0.68f, 1.8f, -0.68f, 2.48f, 0f)
                lineToRelative(5.25f, 5.25f)
                curveToRelative(0.68f, 0.68f, 0.68f, 1.8f, 0f, 2.47f)
                lineToRelative(-5.25f, 5.25f)
                curveToRelative(-0.69f, 0.69f, -1.8f, 0.69f, -2.48f, 0f)
                lineToRelative(-5.25f, -5.24f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -2.48f)
                lineToRelative(5.25f, -5.25f)
                close()
            }
        }.build()
        return _PuzzleCubePiece48!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece48: ImageVector? = null
