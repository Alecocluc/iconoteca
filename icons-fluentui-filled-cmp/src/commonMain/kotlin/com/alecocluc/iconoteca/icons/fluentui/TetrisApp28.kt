package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TetrisApp28: ImageVector
    get() {
        if (_TetrisApp28 != null) {
            return _TetrisApp28!!
        }
        _TetrisApp28 = ImageVector.Builder(
            name = "TetrisApp28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 3.25f)
                curveTo(9f, 2.56f, 9.56f, 2f, 10.25f, 2f)
                horizontalLineTo(15f)
                verticalLineToRelative(6f)
                horizontalLineTo(9f)
                verticalLineTo(3.25f)
                close()
                moveTo(3.25f, 9f)
                curveTo(2.56f, 9f, 2f, 9.56f, 2f, 10.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(8f)
                verticalLineTo(9f)
                horizontalLineTo(3.25f)
                close()
                moveTo(15f, 9f)
                horizontalLineTo(9f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4.75f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(9f)
                close()
                moveToRelative(5.75f, -7f)
                horizontalLineTo(16f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4.75f)
                curveTo(21.44f, 8f, 22f, 7.44f, 22f, 6.75f)
                verticalLineToRelative(-3.5f)
                curveTo(22f, 2.56f, 21.44f, 2f, 20.75f, 2f)
                close()
                moveTo(5f, 20.26f)
                curveToRelative(0f, -0.7f, 0.56f, -1.26f, 1.26f, -1.26f)
                horizontalLineTo(11f)
                verticalLineToRelative(6f)
                horizontalLineTo(6.26f)
                curveTo(5.56f, 25f, 5f, 24.44f, 5f, 23.74f)
                verticalLineToRelative(-3.48f)
                close()
                moveTo(18f, 25f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(7f, -6f)
                verticalLineToRelative(4.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(19f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-4.5f, -7f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _TetrisApp28!!
    }

@Suppress("ObjectPropertyName")
private var _TetrisApp28: ImageVector? = null
