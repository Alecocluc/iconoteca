package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TetrisApp16: ImageVector
    get() {
        if (_TetrisApp16 != null) {
            return _TetrisApp16!!
        }
        _TetrisApp16 = ImageVector.Builder(
            name = "TetrisApp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(9f)
                verticalLineToRelative(3f)
                horizontalLineTo(6f)
                verticalLineTo(2.75f)
                close()
                moveTo(2.75f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(5f)
                verticalLineTo(6f)
                horizontalLineTo(2.75f)
                close()
                moveTo(9f, 6f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(6f)
                close()
                moveToRelative(3.25f, -4f)
                horizontalLineTo(10f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(3f, 11.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(7f, -0.75f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(11f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(0.75f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(3f)
                verticalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _TetrisApp16!!
    }

@Suppress("ObjectPropertyName")
private var _TetrisApp16: ImageVector? = null
