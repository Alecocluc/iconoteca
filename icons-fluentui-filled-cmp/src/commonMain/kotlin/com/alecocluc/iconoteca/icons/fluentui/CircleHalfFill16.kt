package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleHalfFill16: ImageVector
    get() {
        if (_CircleHalfFill16 != null) {
            return _CircleHalfFill16!!
        }
        _CircleHalfFill16 = ImageVector.Builder(
            name = "CircleHalfFill16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 8f)
                arcTo(6f, 6f, 0f, true, true, 2f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(3.5f, 8f)
                horizontalLineToRelative(9f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                close()
            }
        }.build()
        return _CircleHalfFill16!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalfFill16: ImageVector? = null
