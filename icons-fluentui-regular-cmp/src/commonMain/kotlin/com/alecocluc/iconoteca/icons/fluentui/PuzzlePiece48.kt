package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzlePiece48: ImageVector
    get() {
        if (_PuzzlePiece48 != null) {
            return _PuzzlePiece48!!
        }
        _PuzzlePiece48 = ImageVector.Builder(
            name = "PuzzlePiece48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 6.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, 3.5f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-6.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(6.75f)
                horizontalLineTo(11f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(6.75f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(6.75f)
                verticalLineTo(38f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(6.75f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(30f)
                horizontalLineTo(36f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-4.25f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(28.5f)
                verticalLineTo(10f)
                arcTo(3.5f, 3.5f, 0f, false, false, 25f, 6.5f)
                close()
                moveTo(19f, 10f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                horizontalLineToRelative(4.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 39f, 13.75f)
                verticalLineToRelative(6.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 35.25f, 38f)
                horizontalLineTo(31f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                horizontalLineToRelative(-4.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 11f, 34.25f)
                verticalLineTo(30f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                verticalLineToRelative(-4.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 14.75f, 10f)
                horizontalLineTo(19f)
                close()
            }
        }.build()
        return _PuzzlePiece48!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece48: ImageVector? = null
