package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TetrisApp32: ImageVector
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
                moveTo(11.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9f, 4.5f)
                verticalLineToRelative(4.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.48f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 11.5f)
                verticalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 18f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25f, 8.5f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 22.5f, 2f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(11f, 7f)
                horizontalLineTo(18f)
                verticalLineTo(4f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveTo(16f, 9f)
                horizontalLineToRelative(-5f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(-7f, 2f)
                verticalLineToRelative(5f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(9f)
                close()
                moveToRelative(2f, 0f)
                horizontalLineToRelative(5.05f)
                curveToRelative(-0.03f, 0.16f, -0.05f, 0.33f, -0.05f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(12.5f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7f, 23.5f)
                verticalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 30f)
                horizontalLineToRelative(18f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(21f, 23f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(7f, 0f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(23f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-5f, -2f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(21f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-9f, 2f)
                verticalLineToRelative(5f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _TetrisApp32!!
    }

@Suppress("ObjectPropertyName")
private var _TetrisApp32: ImageVector? = null
