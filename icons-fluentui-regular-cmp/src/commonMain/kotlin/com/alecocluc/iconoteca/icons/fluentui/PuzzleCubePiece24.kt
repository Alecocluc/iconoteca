package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzleCubePiece24: ImageVector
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
                moveTo(14.5f, 9.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineToRelative(-9.5f)
                curveTo(3f, 6.45f, 4.46f, 5f, 6.25f, 5f)
                horizontalLineToRelative(8.25f)
                verticalLineToRelative(4.5f)
                close()
                moveToRelative(-10f, 8.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(1.25f)
                close()
                moveTo(9f, 19.5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-3f)
                horizontalLineTo(9f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5.5f, 0f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                close()
                moveTo(4.5f, 15f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                close()
                moveTo(9f, 15f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                horizontalLineTo(9f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(5.5f, 0f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                close()
                moveTo(6.25f, 6.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(9f, 9.5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-3f)
                horizontalLineTo(9f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(9.62f, -7.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(2f, 2f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.27f, 0f, 1.76f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.48f, 0.49f, -1.28f, 0.49f, -1.76f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(-0.77f, 2.88f)
                lineToRelative(1.65f, 1.64f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(-1.65f, -1.65f)
                lineToRelative(-1.65f, 1.65f)
                close()
            }
        }.build()
        return _PuzzleCubePiece24!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece24: ImageVector? = null
