package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TetrisApp20: ImageVector
    get() {
        if (_TetrisApp20 != null) {
            return _TetrisApp20!!
        }
        _TetrisApp20 = ImageVector.Builder(
            name = "TetrisApp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                horizontalLineTo(7f)
                verticalLineTo(2.75f)
                close()
                moveTo(2.75f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(6f)
                verticalLineTo(7f)
                horizontalLineTo(2.75f)
                close()
                moveTo(11f, 7f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(7f)
                close()
                moveToRelative(4.25f, -5f)
                horizontalLineTo(12f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(4f, 14.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                close()
                moveTo(13f, 18f)
                verticalLineToRelative(-4f)
                horizontalLineTo(9f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(5f, -4f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(14f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-3.25f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(13f)
                horizontalLineToRelative(4f)
                verticalLineTo(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _TetrisApp20!!
    }

@Suppress("ObjectPropertyName")
private var _TetrisApp20: ImageVector? = null
