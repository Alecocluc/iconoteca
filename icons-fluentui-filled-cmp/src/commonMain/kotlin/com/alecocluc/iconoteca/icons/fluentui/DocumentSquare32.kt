package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSquare32: ImageVector
    get() {
        if (_DocumentSquare32 != null) {
            return _DocumentSquare32!!
        }
        _DocumentSquare32 = ImageVector.Builder(
            name = "DocumentSquare32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10.75f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineTo(29f)
                verticalLineToRelative(11.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 25.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineTo(18f)
                verticalLineToRelative(7.75f)
                close()
                moveToRelative(2f, -7.61f)
                curveToRelative(0.51f, 0.15f, 0.98f, 0.43f, 1.37f, 0.81f)
                lineToRelative(6.68f, 6.68f)
                curveToRelative(0.38f, 0.39f, 0.66f, 0.86f, 0.81f, 1.37f)
                horizontalLineToRelative(-7.61f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(3.14f)
                close()
            }
        }.build()
        return _DocumentSquare32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare32: ImageVector? = null
