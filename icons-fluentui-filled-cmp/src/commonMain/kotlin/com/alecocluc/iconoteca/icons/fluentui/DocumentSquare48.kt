package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSquare48: ImageVector
    get() {
        if (_DocumentSquare48 != null) {
            return _DocumentSquare48!!
        }
        _DocumentSquare48 = ImageVector.Builder(
            name = "DocumentSquare48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 17.75f)
                curveTo(26f, 20.1f, 27.9f, 22f, 30.25f, 22f)
                horizontalLineTo(42f)
                verticalLineToRelative(15.75f)
                curveTo(42f, 40.1f, 40.1f, 42f, 37.75f, 42f)
                horizontalLineToRelative(-27.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 6f, 37.75f)
                verticalLineToRelative(-27.5f)
                curveTo(6f, 7.9f, 7.9f, 6f, 10.25f, 6f)
                horizontalLineTo(26f)
                verticalLineToRelative(11.75f)
                close()
                moveToRelative(2.5f, -11.38f)
                curveToRelative(0.47f, 0.21f, 0.9f, 0.5f, 1.26f, 0.88f)
                lineToRelative(11f, 10.99f)
                curveToRelative(0.36f, 0.37f, 0.65f, 0.8f, 0.86f, 1.26f)
                horizontalLineTo(30.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(6.37f)
                close()
            }
        }.build()
        return _DocumentSquare48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare48: ImageVector? = null
