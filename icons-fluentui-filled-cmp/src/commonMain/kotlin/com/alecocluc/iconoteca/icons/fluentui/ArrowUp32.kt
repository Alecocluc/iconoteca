package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUp32: ImageVector
    get() {
        if (_ArrowUp32 != null) {
            return _ArrowUp32!!
        }
        _ArrowUp32 = ImageVector.Builder(
            name = "ArrowUp32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 29f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(7.21f)
                lineToRelative(-7.63f, 7.44f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.74f, -1.8f)
                lineToRelative(9.74f, -9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(9.74f, 9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.74f, 1.8f)
                lineTo(17.25f, 7.2f)
                verticalLineToRelative(20.54f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                close()
            }
        }.build()
        return _ArrowUp32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp32: ImageVector? = null
