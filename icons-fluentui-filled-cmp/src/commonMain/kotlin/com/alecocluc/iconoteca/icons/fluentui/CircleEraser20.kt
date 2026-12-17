package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleEraser20: ImageVector
    get() {
        if (_CircleEraser20 != null) {
            return _CircleEraser20!!
        }
        _CircleEraser20 = ImageVector.Builder(
            name = "CircleEraser20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.73f, 17.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -3.53f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineToRelative(0.8f, 0.8f)
                arcToRelative(8f, 8f, 0f, true, false, -8.44f, 8.44f)
                lineToRelative(-0.8f, -0.8f)
                close()
                moveToRelative(7.74f, -7.73f)
                lineToRelative(2.1f, 2.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-3.6f, 3.6f)
                lineToRelative(-4.22f, -4.22f)
                lineToRelative(3.6f, -3.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                close()
                moveToRelative(-2.21f, 8.52f)
                lineToRelative(-4.22f, -4.21f)
                lineToRelative(-0.6f, 0.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(2.1f, 2.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.12f, 0.43f)
                horizontalLineToRelative(4.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2.53f)
                lineToRelative(0.04f, -0.04f)
                close()
            }
        }.build()
        return _CircleEraser20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleEraser20: ImageVector? = null
