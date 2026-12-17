package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareEraser20: ImageVector
    get() {
        if (_SquareEraser20 != null) {
            return _SquareEraser20!!
        }
        _SquareEraser20 = ImageVector.Builder(
            name = "SquareEraser20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.08f, 16f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2.08f)
                curveToRelative(0.37f, 0.09f, 0.71f, 0.26f, 1f, 0.5f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(2.6f)
                arcToRelative(2.47f, 2.47f, 0f, false, true, -0.52f, -1f)
                close()
                moveToRelative(1.36f, 0.47f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.13f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(2.1f, 2.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.13f)
                lineTo(14.22f, 18f)
                horizontalLineToRelative(2.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.12f, -0.44f)
                lineToRelative(-2.1f, -2.1f)
                close()
                moveToRelative(5.61f, -6.32f)
                lineToRelative(-3.6f, 3.6f)
                lineToRelative(2.8f, 2.8f)
                lineToRelative(3.6f, -3.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.71f)
                lineToRelative(-2.1f, -2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
                moveToRelative(-1.5f, 7.1f)
                lineToRelative(-2.8f, -2.8f)
                lineToRelative(-0.6f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.71f)
                lineToRelative(2.1f, 2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0f)
                lineToRelative(0.6f, -0.6f)
                close()
            }
        }.build()
        return _SquareEraser20!!
    }

@Suppress("ObjectPropertyName")
private var _SquareEraser20: ImageVector? = null
