package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleHalfFill20: ImageVector
    get() {
        if (_CircleHalfFill20 != null) {
            return _CircleHalfFill20!!
        }
        _CircleHalfFill20 = ImageVector.Builder(
            name = "CircleHalfFill20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 10f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                horizontalLineToRelative(-13f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _CircleHalfFill20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalfFill20: ImageVector? = null
