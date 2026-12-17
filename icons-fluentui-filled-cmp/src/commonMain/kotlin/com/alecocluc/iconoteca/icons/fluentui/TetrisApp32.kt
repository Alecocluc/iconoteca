package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TetrisApp32: ImageVector
    get() {
        if (_TetrisApp32 != null) {
            return _TetrisApp32!!
        }
        _TetrisApp32 = ImageVector.Builder(
            name = "TetrisApp32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.25f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                verticalLineTo(4.75f)
                close()
                moveTo(4.75f, 11.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(10f)
                verticalLineToRelative(-6f)
                horizontalLineTo(4.75f)
                close()
                moveToRelative(12.75f, 0f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(11.5f)
                close()
                moveTo(24.25f, 4f)
                horizontalLineTo(19f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(7f, 23.13f)
                curveTo(7f, 22.5f, 7.5f, 22f, 8.13f, 22f)
                horizontalLineTo(13f)
                verticalLineToRelative(6f)
                horizontalLineTo(8.12f)
                curveTo(7.5f, 28f, 7f, 27.5f, 7f, 26.87f)
                verticalLineToRelative(-3.75f)
                close()
                moveTo(20.5f, 28f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(1.5f, -6f)
                horizontalLineToRelative(4.88f)
                curveToRelative(0.62f, 0f, 1.12f, 0.5f, 1.12f, 1.13f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 0.62f, -0.5f, 1.12f, -1.13f, 1.12f)
                horizontalLineTo(22f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(1.13f, -7.5f)
                curveToRelative(-0.63f, 0f, -1.13f, 0.5f, -1.13f, 1.13f)
                verticalLineToRelative(4.87f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-4.88f)
                curveToRelative(0f, -0.62f, -0.5f, -1.12f, -1.13f, -1.12f)
                horizontalLineToRelative(-3.75f)
                close()
            }
        }.build()
        return _TetrisApp32!!
    }

@Suppress("ObjectPropertyName")
private var _TetrisApp32: ImageVector? = null
