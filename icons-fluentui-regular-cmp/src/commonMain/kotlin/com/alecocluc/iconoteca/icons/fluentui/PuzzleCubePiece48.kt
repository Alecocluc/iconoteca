package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzleCubePiece48: ImageVector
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
                moveTo(28f, 20f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(15.75f)
                curveTo(38f, 39.2f, 35.2f, 42f, 31.75f, 42f)
                horizontalLineToRelative(-19.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-19.5f)
                curveTo(6f, 12.8f, 8.8f, 10f, 12.25f, 10f)
                horizontalLineTo(28f)
                verticalLineToRelative(10f)
                close()
                moveTo(8.5f, 35.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineTo(16f)
                verticalLineTo(32f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(3.75f)
                close()
                moveToRelative(10f, 3.75f)
                horizontalLineToRelative(7f)
                verticalLineTo(32f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(7.5f)
                close()
                moveToRelative(9.5f, 0f)
                horizontalLineToRelative(3.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(32f)
                horizontalLineTo(28f)
                verticalLineToRelative(7.5f)
                close()
                moveToRelative(-19.5f, -10f)
                horizontalLineTo(16f)
                verticalLineToRelative(-7f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(10f, 0f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(9.5f, 0f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(-7f)
                horizontalLineTo(28f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(-15.75f, -17f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(20f)
                horizontalLineTo(16f)
                verticalLineToRelative(-7.5f)
                horizontalLineToRelative(-3.75f)
                close()
                moveTo(18.5f, 20f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-7.5f)
                horizontalLineToRelative(-7f)
                verticalLineTo(20f)
                close()
                moveTo(36.76f, 3.51f)
                curveToRelative(0.69f, -0.68f, 1.8f, -0.68f, 2.48f, 0f)
                lineToRelative(5.25f, 5.25f)
                curveToRelative(0.68f, 0.68f, 0.68f, 1.8f, 0f, 2.48f)
                lineToRelative(-5.25f, 5.24f)
                curveToRelative(-0.69f, 0.69f, -1.8f, 0.69f, -2.48f, 0f)
                lineToRelative(-5.25f, -5.24f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -2.48f)
                lineToRelative(5.25f, -5.25f)
                close()
                moveTo(33.81f, 10f)
                lineTo(38f, 14.19f)
                lineToRelative(4.19f, -4.2f)
                lineToRelative(-4.2f, -4.18f)
                lineTo(33.82f, 10f)
                close()
            }
        }.build()
        return _PuzzleCubePiece48!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCubePiece48: ImageVector? = null
