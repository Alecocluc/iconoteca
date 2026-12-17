package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentSquare24: ImageVector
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
                moveTo(13.13f, 3f)
                curveToRelative(0.6f, 0f, 1.17f, 0.24f, 1.59f, 0.66f)
                lineToRelative(5.62f, 5.62f)
                curveToRelative(0.42f, 0.42f, 0.66f, 1f, 0.66f, 1.6f)
                verticalLineToRelative(7.87f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 21f, 3f, 20f, 3f, 18.75f)
                verticalLineTo(5.25f)
                curveTo(3f, 4.01f, 4f, 3f, 5.25f, 3f)
                horizontalLineToRelative(7.88f)
                close()
                moveTo(5.25f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(11f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4.5f)
                horizontalLineTo(5.25f)
                close()
                moveTo(14.5f, 9f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.44f)
                lineTo(14.5f, 5.56f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _DocumentSquare24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare24: ImageVector? = null
