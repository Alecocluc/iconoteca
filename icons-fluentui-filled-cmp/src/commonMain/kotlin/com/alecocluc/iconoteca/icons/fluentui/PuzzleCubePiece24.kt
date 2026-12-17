package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PuzzleCubePiece24: ImageVector
    get() {
        if (_PuzzleCubePiece24 != null) {
            return _PuzzleCubePiece24!!
        }
        _PuzzleCubePiece24 = ImageVector.Builder(
            name = "PuzzleCubePiece24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 21f)
                horizontalLineToRelative(-0.75f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(17f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(6.5f, 0f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(5.5f, -3.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(15f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(0.75f)
                close()
                moveTo(7f, 15.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(6.5f, 0f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(5.5f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(5f)
                close()
                moveTo(7f, 9f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                curveTo(3f, 6.45f, 4.46f, 5f, 6.25f, 5f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(6.5f, 0f)
                horizontalLineToRelative(-5f)
                verticalLineTo(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(5.12f, -7.38f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(2f, 2f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.27f, 0f, 1.76f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.48f, 0.49f, -1.28f, 0.49f, -1.76f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _PuzzleCubePiece24!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece24: ImageVector? = null
