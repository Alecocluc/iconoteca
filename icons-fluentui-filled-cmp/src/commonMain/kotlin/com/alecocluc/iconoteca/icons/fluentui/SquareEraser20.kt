package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareEraser20: ImageVector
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
                moveToRelative(8.73f, 13.64f)
                lineToRelative(4.9f, -4.9f)
                arcTo(2.48f, 2.48f, 0f, false, true, 17f, 8.59f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(2.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.13f, -3.36f)
                close()
                moveToRelative(7.74f, -4.2f)
                lineToRelative(2.1f, 2.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-3.6f, 3.6f)
                lineToRelative(-4.22f, -4.22f)
                lineToRelative(3.6f, -3.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                close()
                moveToRelative(-2.21f, 8.52f)
                lineToRelative(-4.22f, -4.22f)
                lineToRelative(-0.6f, 0.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.13f)
                lineToRelative(2.1f, 2.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.12f, 0.43f)
                horizontalLineToRelative(4.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2.53f)
                lineToRelative(0.04f, -0.04f)
                close()
            }
        }.build()
        return _SquareEraser20!!
    }

@Suppress("ObjectPropertyName")
private var _SquareEraser20: ImageVector? = null
