package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSquare20: ImageVector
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
                moveTo(11f, 7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(4.5f)
                close()
                moveToRelative(1f, -4.4f)
                curveToRelative(0.3f, 0.1f, 0.57f, 0.26f, 0.8f, 0.49f)
                lineTo(16.4f, 7.2f)
                arcToRelative(2f, 2f, 0f, false, true, 0.49f, 0.79f)
                horizontalLineToRelative(-4.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.1f)
                close()
            }
        }.build()
        return _DocumentSquare20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare20: ImageVector? = null
