package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentSquare20: ImageVector
    get() {
        if (_DocumentSquare20 != null) {
            return _DocumentSquare20!!
        }
        _DocumentSquare20 = ImageVector.Builder(
            name = "DocumentSquare20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.38f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineToRelative(3.62f, 3.62f)
                arcTo(2f, 2f, 0f, false, true, 17f, 8.62f)
                verticalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6.38f)
                close()
                moveTo(5f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9f)
                horizontalLineToRelative(-3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 11f, 7.5f)
                verticalLineTo(4f)
                horizontalLineTo(5f)
                close()
                moveToRelative(7f, 3.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.28f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -0.07f, -0.09f)
                lineTo(12.09f, 4.3f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -0.09f, -0.07f)
                verticalLineTo(7.5f)
                close()
            }
        }.build()
        return _DocumentSquare20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare20: ImageVector? = null
