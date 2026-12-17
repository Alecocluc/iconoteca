package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSquare24: ImageVector
    get() {
        if (_DocumentSquare24 != null) {
            return _DocumentSquare24!!
        }
        _DocumentSquare24 = ImageVector.Builder(
            name = "DocumentSquare24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(7.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 21f, 3f, 20f, 3f, 18.75f)
                verticalLineTo(5.25f)
                curveTo(3f, 4.01f, 4f, 3f, 5.25f, 3f)
                horizontalLineTo(13f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(1.5f, -5.53f)
                lineToRelative(0.22f, 0.19f)
                lineToRelative(5.62f, 5.62f)
                lineToRelative(0.2f, 0.22f)
                horizontalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.47f)
                close()
            }
        }.build()
        return _DocumentSquare24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare24: ImageVector? = null
